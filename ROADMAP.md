# Roadmap — QDLC API

Plateforme de réservation de parties de jeu de rôle sur table, à destination 
d'**associations** et de **conventions**. Parties **gratuites**


---

## État actuel (socle)

- `User` (auth JWT), `Game` (partie), `Session`, `GameSystem` (référentiel de JDR).
- CRUD des parties + pagination, création de sessions (avec validation date future).
- Ownership sur les parties (`Game.isOwnedBy`), gestion d'erreurs RFC 9457 (ProblemDetail).
- Cycle de vie partiel : `GameStatus` = `OPEN` / `CANCELLED` / `DRAFT`.
- Migrations Flyway (`V1`→`V3`), tests E2E (Testcontainers), Spotless + Checkstyle.

---

## Phase 0 — Cœur « réservation » (mono-asso, immédiat)

Ne dépend pas des associations. C'est la priorité : le verbe « réserver » est encore stubbé.

- [ ] **Inscription d'un joueur** à une partie (`gameSignup` / `Game.registerPlayer`) :
      règles déjà écrites en commentaire à activer.
  - refuser si partie **annulée**, **complète** (`players.size() >= nbPlayers`), ou **déjà inscrit**.
- [ ] **Désinscription** (un joueur quitte une partie).
- [ ] Tests E2E : 201 inscription, 409/400 complet, doublon, annulée.
- [ ] *(plus tard)* **Liste d'attente** quand la partie est complète.

## Phase 1 — Multi-tenant : associations & rôles

**Étape structurante.** Pose la frontière multi-organisations. Coûteux à rétro-installer,
donc à concevoir proprement.

- [ ] Entité **`Association`** (l'organisation / tenant).
- [ ] Entité **`Membership`** (User ↔ Association) — **un user peut appartenir à plusieurs assos**.
  - porte un **ensemble de rôles** cumulables : `Set<AssociationRole>` = `{ADMIN, GAME_MASTER, MEMBER}`.
  - `MEMBER` = socle implicite ; `ADMIN` / `GAME_MASTER` = additifs.
- [ ] **Visibilité de partie** : `Game` appartient à une asso **ou** est **PUBLIQUE**
      (`association_id` nullable, ou enum de visibilité).
- [ ] **Autorisation contextuelle** : service de permissions
      (« cet user a-t-il le rôle X dans cette asso ? ») au lieu de checks éparpillés.
- [ ] Un **MJ** crée des parties **dans son asso** ou **publiques**.

### Décisions de conception (actées)

- **Adhésion ≠ participation** :
  - *adhésion* (membre d'une asso, avec des rôles) → gouverne ce qu'on peut **gérer/créer** ;
  - *participation* (s'inscrire à une partie) → gouverne **où on joue**.
- **Règles d'inscription selon la visibilité** :
  - partie d'asso → réservée aux **membres** de cette asso ;
  - partie **publique** → ouverte à **tout le monde**, sans condition d'adhésion.
- **Plusieurs adhésions** autorisées (une seule = trop limitant, les conventions mélangent les assos).

## Phase 2 — Gestion par les admins

- [ ] **Validation des sessions** par un admin d'asso :
      statut de session `PENDING → VALIDATED / REJECTED`.
- [ ] **Calendrier** : vue/requêtes sur les sessions d'une asso (par date, par statut).
      Pas forcément une nouvelle entité — une projection sur `Session`.
- [ ] Voir **qui est inscrit** à quelle partie (vue admin).

## Phase 3 — Gestion des membres

- [ ] Rejoindre / quitter une asso ; inviter un membre.
- [ ] Un admin **attribue / retire des rôles** aux membres.

## Phase 4 — Notifications & communication

- [ ] **Notifications** aux membres (session ajoutée/modifiée/annulée) — sous-système
      **asynchrone** (email/events), à isoler derrière des événements de domaine.
- [ ] *(optionnel)* Commentaires / messages sur une partie.

---

## Enrichissements du modèle 
- [ ] **One-shot vs campagne** (1 session vs plusieurs) → change les règles d'inscription.
- [ ] **`minPlayers`** (en plus de `nbPlayers` = max) : session confirmée si le minimum est atteint.
- [ ] **Session en ligne vs présentiel** (lieu OU lien visio).
- [ ] **Date limite d'inscription** (`registrationDeadline`).
- [ ] **Machine à états complète** de la partie :
      `DRAFT → OPEN → (FULL) → COMPLETED`, et `→ CANCELLED`, chaque transition = méthode de domaine.
- [ ] **Recherche / filtres** de parties : par `GameSystem`, lieu, date, disponibilité ; « mes parties ».

---

## Feedback sur les parties

Permet aux joueurs de laisser un avis sur une partie jouée (reflète indirectement le MJ).

**Dépend de** : l'inscription (Phase 0, pour connaître les participants) et d'une notion de
**partie terminée** (statut `COMPLETED` / sessions passées).

- [ ] Entité **`Feedback`** : `author (User)`, `game (Game)`, `note (1-5)`, `comment (texte)`, `createdAt`.
- [ ] **Règles métier** (dans le domaine) :
  - l'auteur doit avoir **participé** à la partie (présent dans `players`) ;
  - la partie doit être **terminée** ;
  - **un seul feedback par (auteur, partie)** (contrainte unique).
- [ ] **Note (1-5) + commentaire** (le commentaire peut être optionnel).
- [ ] Endpoints : créer / lister les feedbacks d'une partie.
- [ ] *(plus tard)* **Réputation du MJ** = agrégation (moyenne) des notes de ses parties.
- [ ] *(plus tard)* **Modération** : masquer un feedback abusif.

---

## Conventions / événements publics

Pas de concept dédié pour l'instant : une **convention = un ensemble de parties publiques**
sur une période. Un vrai concept « convention / hôte » ne sera introduit que si le besoin
de les organiser explicitement se confirme.