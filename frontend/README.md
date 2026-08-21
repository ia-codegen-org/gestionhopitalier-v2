# GestionHopitalier-frontend

Application Angular générée automatiquement par **IA-CodeGen**.

## 📋 Prérequis

- Node.js 18+
- npm

## 🚀 Guide de démarrage — Frontend Angular

1. **Accéder au dossier**
   ```bash
   cd gestionhopitalier-frontend
   ```

2. **Installer les dépendances**
   ```bash
   npm install
   ```

3. **Installer Angular Material**
   ```bash
   npm install @angular/material @angular/cdk
   ```
   ⚠️ Obligatoire — requis pour les composants UI

4. **Installer les outils de test** _(optionnel)_
   ```bash
   npm install --save-dev karma karma-chrome-launcher karma-coverage karma-jasmine karma-jasmine-html-reporter @types/jasmine
   ```
   Nécessaire pour exécuter les tests unitaires générés (`ng test`)

5. **Lancer le serveur de développement**
   ```bash
   ng serve
   ```
   Ouvrir → http://localhost:4200

6. **S'assurer que le backend tourne**
   ```
   http://localhost:8080
   ```
   Le frontend communique avec le backend Spring Boot

7. **Lancer les tests unitaires** _(optionnel)_
   ```bash
   ng test --watch=false --browsers=ChromeHeadless
   ```
   Exécute les tests Jasmine/Karma générés automatiquement pour chaque service


## ⚙️ Variables d'environnement

Angular n'utilise pas de fichier `.env` : la configuration se trouve dans `src/environments/`.

| Fichier                 | Utilisé pour                          | Variable à modifier                       |
|--------------------------|-----------------------------------------|---------------------------------------------|
| `environment.ts`         | mode développement (`npm start`)        | `apiUrl` (défaut `http://localhost:8080`)    |
| `environment.prod.ts`    | build de production (`npm run build`)   | `apiUrl` (défaut `https://api.monapp.com`)   |

Pour pointer vers un autre backend, éditez `apiUrl` dans le fichier correspondant :

```ts
export const environment = {
  production: false,
  apiUrl: 'http://localhost:9090'
};
```

## 🏗️ Build de production

```bash
npm run build
```
Les fichiers générés se trouvent dans `dist/`.

## 🔐 Authentification

Ce frontend intègre un module d'authentification (connexion, inscription, mot de passe oublié).
Le token JWT reçu du backend est stocké puis ajouté automatiquement aux requêtes HTTP
via l'intercepteur `auth.interceptor.ts`.

## 🗺️ Pages disponibles

| Route | Page | Accès |
|---|---|---|
| `/login` | Connexion | Public |
| `/forgot-password` | Mot de passe oublié | Public |
| `/reset-password` | Réinitialisation du mot de passe | Public |
| `/account-blocked` | Compte bloqué | Public |
| `/` | Accueil | Authentifié |
| `/dashboard` | Tableau de bord | Authentifié |
| `/profile` | Profil utilisateur | Authentifié |
| `/change-password` | Changer le mot de passe | Authentifié |
| `/medecin` | Liste Medecin | Authentifié |
| `/medecin/new` | Création Medecin | Authentifié |
| `/medecin/edit/:id` | Édition Medecin | Authentifié |
| `/medecin/view/:id` | Détail Medecin | Authentifié |
| `/medecingeneraliste` | Liste MedecinGeneraliste | Authentifié |
| `/medecingeneraliste/new` | Création MedecinGeneraliste | Authentifié |
| `/medecingeneraliste/edit/:id` | Édition MedecinGeneraliste | Authentifié |
| `/medecingeneraliste/view/:id` | Détail MedecinGeneraliste | Authentifié |
| `/medecinspecialiste` | Liste MedecinSpecialiste | Authentifié |
| `/medecinspecialiste/new` | Création MedecinSpecialiste | Authentifié |
| `/medecinspecialiste/edit/:id` | Édition MedecinSpecialiste | Authentifié |
| `/medecinspecialiste/view/:id` | Détail MedecinSpecialiste | Authentifié |
| `/patient` | Liste Patient | Authentifié |
| `/patient/new` | Création Patient | Authentifié |
| `/patient/edit/:id` | Édition Patient | Authentifié |
| `/patient/view/:id` | Détail Patient | Authentifié |
| `/servicehospitalier` | Liste ServiceHospitalier | Authentifié |
| `/rendezvous` | Liste RendezVous | Authentifié |
| `/salle` | Liste Salle | Authentifié |
| `/dossiermedical` | Liste DossierMedical | Authentifié |
| `/access-denied` | Accès refusé | Authentifié |
| `/**` | Page 404 | - |


## 🧩 Entités générées

Medecin, MedecinGeneraliste, MedecinSpecialiste, Patient, ServiceHospitalier, RendezVous, Salle, DossierMedical

## 🧪 Tests

```bash
npm test
```
