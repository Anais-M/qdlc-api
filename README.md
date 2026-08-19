# QDLC API

API de réservation de parties de jeu de rôle sur table (« Que Des Lancers Critiques »).

## Prérequis

- Java 21
- Docker (pour les tests d'intégration via Testcontainers)

## Build & tests

```bash
./mvnw verify
```

Lance la compilation, la vérification de format (Spotless), Checkstyle (google_checks),
les tests E2E (Testcontainers + REST-assured) et le rapport de couverture JaCoCo.

> Les tests démarrent un conteneur MySQL via Testcontainers : Docker doit tourner.

## Formatage du code (Spotless)

Le format suit le style **google-java-format**. Il est vérifié pendant `./mvnw verify` :
un fichier mal formaté fait **échouer le build**.

```bash
./mvnw spotless:apply     # reformate tous les fichiers (à lancer avant de commit)
./mvnw spotless:check     # vérifie sans modifier (ce que fait la CI)
```

## Migrations de base de données (Flyway)

Le schéma est géré par **Flyway** ; Hibernate est en `ddl-auto: validate` (vérifie seulement que le schéma correspond aux entités).

- Les migrations vivent dans `src/main/resources/db/migration`.
- Nommage : `V<n>__description.sql` (ex. `V2__replace_game_deleted_with_status.sql`).
  Les versions doivent se suivre et **une migration déjà appliquée ne se modifie pas** :
  pour changer le schéma, on ajoute une **nouvelle** migration `V<n+1>`.

Flyway applique automatiquement les migrations en attente **au démarrage de
l'application** :

```bash
./mvnw spring-boot:run
```

> Les tests (Testcontainers) rejouent toutes les migrations sur une base neuve à chaque
> exécution : un `./mvnw verify` vert garantit que les migrations sont cohérentes.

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
