# QDLC API

API de réservation de parties de jeu de rôle sur table (« Que Des Lancers Critiques »).

## Architecture

Le projet suit une **architecture hexagonale** (ports & adapters) "light" :
La logique métier est isolée de l'implémentation technique avec simplifications adaptées à la taille du projet.

### Organisation

Le code est découpé par **contexte métier** (`tabletop`, `booking`, `organisation`,
`notification`, `identity`). Chaque contexte a les mêmes couches :

- `domain` : les entités et les règles métier, sans dépendance au web ;
- `application` : les cas d'usage ;
- `infrastructure` : les adapters techniques (accès base, autres contextes) ;
- `presentation` : les controllers REST.

La règle : les dépendances pointent toujours **vers l'intérieur**. Un controller dépend
d'un cas d'usage (une interface), jamais d'une classe de service concrète.

Dans `application`, les interfaces d'entrée et de sortie sont séparées :

- `port/in` — les cas d'usage exposés (ce qu'on peut demander à l'appli) ;
- `port/out` — ce dont l'appli a besoin de l'extérieur ;
- `service` — l'implémentation des cas d'usage.

### Cas d'usage : `UseCase` et `Query`

Chaque action est une petite interface dédiée, en distinguant les deux natures :

- `...UseCase` pour les **écritures** (`CreateGameUseCase`, `DeleteGameUseCase`…) ;
- `...Query` pour les **lectures** (`GetGameQuery`, `ListGamesQuery`), en
  `@Transactional(readOnly = true)`.

Un controller n'injecte que les cas d'usage dont il se sert.

### Ports sortants

Ce dont un contexte a besoin de l'extérieur passe par une interface `...Port`
(`OrganizationLookupPort`, `GameLookupPort`), implémentée par un adapter dans
`infrastructure`. Exception assumée : les repositories gardent le nom `...Repository`
(Spring Data), parce que c'est déjà un nom de port clair.

### Un service par agrégat, sauf exception

Plutôt qu'une classe par cas d'usage (vite verbeux sur du CRUD), le projet garde **un service
cohésif par agrégat** : `GameService` fait list / get / update / delete. Un cas d'usage est
extrait dans sa propre classe seulement quand il a une vraie complexité et des dépendances
différentes, par exemple `CreateGameService` (association, sessions…). Le découpage se fait sur
la cohésion, pas sur le nombre de méthodes.

### Raccourcis assumés

Comme c'est un **monolithe modulaire** et pas un système en microservices, certaines choses
sont volontairement simplifiées :

- **DTO partagés** entre le web et les cas d'usage tant que leur forme est identique
  (pas d'objets `Command` dupliqués) ;
- **entités JPA = entités du domaine** (pas de couche de mapping séparée) ;
- **références directes entre contextes** : une `Registration` pointe l'entité `Game`,
  un `Game` pointe l'`Organization`. Le couplage reste acceptable à cette échelle.

### Temps réel (notifications)

Les notifications sont déclenchées par des **événements applicatifs** émis une fois la
transaction committée (`@TransactionalEventListener(AFTER_COMMIT)`), puis poussées au
client en **SSE** (Server-Sent Events). La notification est d'abord persistée, puis
envoyée seulement après le commit réel : on ne notifie jamais quelque chose qui n'aurait
pas été sauvegardé.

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
