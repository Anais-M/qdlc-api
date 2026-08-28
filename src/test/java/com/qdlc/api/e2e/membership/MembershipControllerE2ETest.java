package com.qdlc.api.e2e.membership;

import static org.hamcrest.Matchers.equalTo;

import com.qdlc.api.e2e.BaseE2ETest;
import com.qdlc.api.e2e.auth.dto.SignupRequest;
import com.qdlc.api.e2e.auth.support.AuthSteps;
import com.qdlc.api.e2e.membership.support.MembershipSteps;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.identity.domain.UserRepository;
import com.qdlc.api.organisation.domain.Membership;
import com.qdlc.api.organisation.domain.MembershipRepository;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.organisation.domain.OrganizationRepository;
import com.qdlc.api.organisation.domain.enums.MembershipStatus;
import com.qdlc.api.organisation.domain.enums.OrganizationRole;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Verifies the org-scoped role authorization on membership endpoints: ADMIN-only actions return 200
 * for an ACTIVE admin and 403 for a non-admin.
 */
class MembershipControllerE2ETest extends BaseE2ETest {

  private static final String PASSWORD = "Password123!?";
  private static final SignupRequest ADMIN =
      new SignupRequest("admin@asso.test", PASSWORD, "Admin");
  private static final SignupRequest APPLICANT =
      new SignupRequest("applicant@asso.test", PASSWORD, "Applicant");
  private static final SignupRequest OUTSIDER =
      new SignupRequest("outsider@asso.test", PASSWORD, "Outsider");

  @Autowired private UserRepository userRepository;
  @Autowired private OrganizationRepository organizationRepository;
  @Autowired private MembershipRepository membershipRepository;

  private MembershipSteps adminSteps;
  private MembershipSteps applicantSteps;
  private MembershipSteps outsiderSteps;

  private Long orgId;
  private Long pendingMembershipId;

  @BeforeEach
  void setup() {
    AuthSteps adminAuth = signupAndLogin(ADMIN);
    AuthSteps applicantAuth = signupAndLogin(APPLICANT);
    AuthSteps outsiderAuth = signupAndLogin(OUTSIDER);

    adminSteps = new MembershipSteps(adminAuth);
    applicantSteps = new MembershipSteps(applicantAuth);
    outsiderSteps = new MembershipSteps(outsiderAuth);

    // The admin: an ACTIVE membership carrying the ADMIN role.
    User admin = userRepository.findByEmail(ADMIN.email()).orElseThrow();

    Organization org =
        organizationRepository.save(
            Organization.builder()
                .name("Asso Test")
                .city("Lyon")
                .contact("contact@asso.test")
                .createdBy(admin)
                .build());
    orgId = org.getId();

    Membership adminMembership =
        Membership.builder().user(admin).organization(org).status(MembershipStatus.ACTIVE).build();
    adminMembership.grantRole(OrganizationRole.ADMIN, null);
    membershipRepository.save(adminMembership);

    // The applicant: a PENDING membership to approve/revoke.
    User applicant = userRepository.findByEmail(APPLICANT.email()).orElseThrow();
    pendingMembershipId = membershipRepository.save(Membership.request(applicant, org)).getId();
  }

  @AfterEach
  void cleanUp() {
    membershipRepository.deleteAll();
    organizationRepository.deleteAll();
    userRepository.deleteAll();
  }

  @Test
  void shouldLetAnyAuthenticatedUserJoin() {
    outsiderSteps.join(orgId).statusCode(201).body("status", equalTo("PENDING"));
  }

  @Test
  void shouldListMembershipsAsAdmin() {
    adminSteps.list(orgId).statusCode(200);
  }

  @Test
  void shouldForbidListMembershipsAsNonAdmin() {
    outsiderSteps.list(orgId).statusCode(403);
  }

  @Test
  void shouldApproveAsAdmin() {
    adminSteps.approve(pendingMembershipId).statusCode(200).body("status", equalTo("ACTIVE"));
  }

  @Test
  void shouldForbidApproveAsNonAdmin() {
    outsiderSteps.approve(pendingMembershipId).statusCode(403);
  }

  @Test
  void shouldRejectAsAdmin() {
    adminSteps.reject(pendingMembershipId).statusCode(200).body("status", equalTo("REJECTED"));
  }

  @Test
  void shouldForbidRejectAsNonAdmin() {
    outsiderSteps.reject(pendingMembershipId).statusCode(403);
  }

  @Test
  void shouldRevokeActiveMemberAsAdmin() {
    adminSteps.approve(pendingMembershipId).statusCode(200);
    adminSteps
        .revoke(pendingMembershipId, "Comportement inapproprié")
        .statusCode(200)
        .body("status", equalTo("REVOKED"))
        .body("statusReason", equalTo("Comportement inapproprié"));
  }

  @Test
  void shouldForbidRevokeAsNonAdmin() {
    outsiderSteps.revoke(pendingMembershipId, "peu importe").statusCode(403);
  }

  @Test
  void shouldCancelOwnMembership() {
    applicantSteps.cancel(pendingMembershipId).statusCode(200).body("status", equalTo("CANCELLED"));
  }

  @Test
  void shouldForbidCancelOthersMembership() {
    outsiderSteps.cancel(pendingMembershipId).statusCode(403);
  }

  private AuthSteps signupAndLogin(SignupRequest request) {
    AuthSteps auth = new AuthSteps();
    auth.signupAndLogin(request);
    return auth;
  }
}
