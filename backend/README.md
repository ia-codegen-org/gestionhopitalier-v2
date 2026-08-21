# GestionHopitalier

Backend Spring Boot généré automatiquement par **IA-CodeGen**.

## 📋 Prérequis

- Java 17+
- PostgreSQL en cours d'exécution (aucune installation de Maven requise, le wrapper `mvnw` est fourni)

## 🚀 Démarrage rapide

1. Créer la base de données PostgreSQL :
   ```sql
   CREATE DATABASE gestionhopitalier;
   ```
2. Lancer l'application :
   ```bash
   ./mvnw spring-boot:run        # Linux / macOS
   mvnw.cmd spring-boot:run      # Windows
   ```
3. API disponible sur : http://localhost:8080
4. Documentation Swagger : http://localhost:8080/swagger-ui/index.html

## ⚙️ Variables d'environnement

La configuration se trouve dans `src/main/resources/application.properties`.
Chaque valeur `${VARIABLE:defaut}` peut être surchargée par une variable d'environnement
système, sans modifier le fichier :

| Variable        | Description                             | Valeur par défaut          |
|-----------------|-------------------------------------------|------------------------------|
| `DB_PASSWORD`   | Mot de passe PostgreSQL                    | `changeme`                    |
| `MAIL_USERNAME` | Identifiant SMTP (envoi d'emails)          | `changeme@gmail.com`          |
| `MAIL_PASSWORD` | Mot de passe SMTP                          | `changeme`                    |
| `MAIL_FROM`     | Adresse d'expédition des emails            | `noreply@gestionhopitalier.com`              |
| `FRONTEND_URL`  | URL du frontend (liens dans les emails)    | `http://localhost:4200`       |

Exemple pour changer une variable sans toucher au code :

```bash
# Linux / macOS
export DB_PASSWORD=monMotDePasse
./mvnw spring-boot:run

# Windows (PowerShell)
$env:DB_PASSWORD = "monMotDePasse"
.\mvnw.cmd spring-boot:run
```

Vous pouvez aussi modifier directement la valeur par défaut dans `application.properties`
(partie après le `:` dans `${VARIABLE:defaut}`).

Autres réglages utiles dans `application.properties` :
- `server.port` — port HTTP de l'application (défaut `8080`)
- `spring.datasource.url` — URL de connexion PostgreSQL
- `spring.jpa.hibernate.ddl-auto` — stratégie de synchronisation du schéma (`update` par défaut)

## 🔐 Authentification

La sécurité est activée sur ce projet (JWT).

- Inscription : `POST /api/auth/register`
- Connexion : `POST /api/auth/login`
- Envoyer le token reçu dans l'en-tête `Authorization: Bearer <token>` pour accéder aux routes protégées.

## 🧩 Entités générées

Medecin, MedecinGeneraliste, MedecinSpecialiste, Patient, ServiceHospitalier, RendezVous, Salle, DossierMedical

## 📡 Endpoints générés

Documentation interactive (tester les requêtes) : http://localhost:8080/swagger-ui/index.html

### Authentification

| Méthode | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Inscription |
| POST | `/auth/login` | Connexion — retourne le token JWT |
| GET | `/auth/users/{id}` | Détail d'un utilisateur |
| PATCH | `/auth/users/{id}/block` | Bloquer un utilisateur |
| PATCH | `/auth/users/{id}/unblock` | Débloquer un utilisateur |
| PATCH | `/auth/change-password` | Changer son mot de passe |
| POST | `/auth/forgot-password` | Demander une réinitialisation |
| POST | `/auth/reset-password` | Réinitialiser le mot de passe |
| GET | `/api/users` | Liste globale des utilisateurs (lecture seule) |
| GET | `/api/users/{id}` | Détail d'un utilisateur |

### Par entité

**Medecin** — `/api/medecin`

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/medecin` | Lister |
| GET | `/api/medecin/count` | Compter |
| GET | `/api/medecin/{id}` | Détail |
| POST | `/api/medecin` | Créer |
| PUT | `/api/medecin/{id}` | Modifier |
| DELETE | `/api/medecin/{id}` | Supprimer |

**MedecinGeneraliste** — `/api/medecingeneraliste`

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/medecingeneraliste` | Lister |
| GET | `/api/medecingeneraliste/count` | Compter |
| GET | `/api/medecingeneraliste/{id}` | Détail |
| POST | `/api/medecingeneraliste` | Créer |
| PUT | `/api/medecingeneraliste/{id}` | Modifier |
| DELETE | `/api/medecingeneraliste/{id}` | Supprimer |

**MedecinSpecialiste** — `/api/medecinspecialiste`

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/medecinspecialiste` | Lister |
| GET | `/api/medecinspecialiste/count` | Compter |
| GET | `/api/medecinspecialiste/{id}` | Détail |
| POST | `/api/medecinspecialiste` | Créer |
| PUT | `/api/medecinspecialiste/{id}` | Modifier |
| DELETE | `/api/medecinspecialiste/{id}` | Supprimer |

**Patient** — `/api/patient`

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/patient` | Lister |
| GET | `/api/patient/count` | Compter |
| GET | `/api/patient/{id}` | Détail |
| POST | `/api/patient` | Créer |
| PUT | `/api/patient/{id}` | Modifier |
| DELETE | `/api/patient/{id}` | Supprimer |

**ServiceHospitalier** — `/api/servicehospitalier`

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/servicehospitalier` | Lister |
| GET | `/api/servicehospitalier/count` | Compter |
| GET | `/api/servicehospitalier/{id}` | Détail |
| POST | `/api/servicehospitalier` | Créer |
| PUT | `/api/servicehospitalier/{id}` | Modifier |
| DELETE | `/api/servicehospitalier/{id}` | Supprimer |

**RendezVous** — `/api/rendezvous`

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/rendezvous` | Lister |
| GET | `/api/rendezvous/count` | Compter |
| GET | `/api/rendezvous/{id}` | Détail |
| POST | `/api/rendezvous` | Créer |
| PUT | `/api/rendezvous/{id}` | Modifier |
| DELETE | `/api/rendezvous/{id}` | Supprimer |

**Salle** — `/api/salle`

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/salle` | Lister |
| GET | `/api/salle/count` | Compter |
| GET | `/api/salle/{id}` | Détail |
| POST | `/api/salle` | Créer |
| PUT | `/api/salle/{id}` | Modifier |
| DELETE | `/api/salle/{id}` | Supprimer |

**DossierMedical** — `/api/dossiermedical`

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/dossiermedical` | Lister |
| GET | `/api/dossiermedical/count` | Compter |
| GET | `/api/dossiermedical/{id}` | Détail |
| POST | `/api/dossiermedical` | Créer |
| PUT | `/api/dossiermedical/{id}` | Modifier |
| DELETE | `/api/dossiermedical/{id}` | Supprimer |

> Des endpoints supplémentaires peuvent exister selon les relations entre entités (ex: navigation vers une entité liée) — voir Swagger pour la liste exhaustive.

## 🧪 Tests

```bash
./mvnw test
```
