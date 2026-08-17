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

L'application a besoin d'une base MySQL.

```bash
docker compose up -d        # démarre MySQL (qdlc_database) sur localhost:3306
./mvnw spring-boot:run
```

Les endpoints sont préfixés par `/api` (ex. `POST /api/auth/signup`, `GET /api/games`).
Documentation OpenAPI sur `/swagger-ui.html` une fois l'application démarrée.

### Données de démo (profil `dev`)

Le profil `dev` active un seeder (`DevDataSeeder`) qui insère au démarrage un
utilisateur MJ (`gm@dev.local`) et 30 parties de démonstration (ne fait rien si des parties existent
déjà) et ne s'active **jamais** en test/CI/prod.

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Pour reset : `docker compose down -v && docker compose up -d`.
