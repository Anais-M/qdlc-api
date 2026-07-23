# QDLC API

API de réservation de parties de jeu de rôle sur table (« Que Des Lancers Critiques »).

## Prérequis

- Java 21
- Docker (pour les tests d'intégration via Testcontainers)

## Build & tests

```bash
./mvnw verify
```

Lance la compilation, Checkstyle (google_checks), les tests E2E (Testcontainers +
REST-assured) et le rapport de couverture JaCoCo.

> Les tests démarrent un conteneur MySQL via Testcontainers : Docker doit tourner.

## Lancer en local

Nécessite une base MySQL accessible (voir `src/main/resources/application.yml`).

```bash
./mvnw spring-boot:run
```

Documentation OpenAPI disponible sur `/swagger-ui.html` une fois l'application démarrée.

## Architecture

Voir la spec de conception : `docs/superpowers/specs/2026-07-22-qdlc-api-cleanup-design.md`.
