# AndroidSamples

<p align="center">
  <strong>Exemples Android Enterprise, profils professionnels et démonstrateurs Kotlin.</strong>
</p>

<p align="left">
  <a href="https://github.com/teremuhamblin/AndroidSamples/actions/workflows/android-ci.yml">
  <img alt="Android CI" src="https://img.shields.io/github/actions/workflow/status/teremuhamblin/AndroidSamples/android-ci.yml?branch=main&label=Android%20CI&style=for-the-badge&logo=githubactions&logoColor=white">
  </a>
  <a href="https://github.com/teremuhamblin/AndroidSamples/actions/workflows/lint-check.yml">
  <img alt="Lint Check" src="https://img.shields.io/github/actions/workflow/status/teremuhamblin/AndroidSamples/lint-check.yml?branch=main&label=Lint&style=for-the-badge&logo=android&logoColor=white">
  </a>
</p>

---

<p align="left">
  <img alt="Licence Apache 2.0" src="https://img.shields.io/github/license/teremuhamblin/AndroidSamples?style=for-the-badge&color=blueviolet">
  <img alt="Langage Kotlin" src="https://img.shields.io/badge/Kotlin-Android-blueviolet?style=for-the-badge&logo=kotlin&logoColor=white">
</p>

---

**AndroidSamples** est une collection de démonstrateurs Android centrée sur Android Enterprise, le provisioning des appareils, les politiques d’administration et les environnements de travail gérés.

> **État du projet :** dépôt en construction. Le module `provisioning-qr` est le premier démonstrateur intégré à Gradle. Les autres dossiers décrits dans la documentation constituent une feuille de route et ne sont pas tous des modules applicatifs disponibles dans l’état actuel du dépôt.

## Aperçu

| Domaine | Couverture actuelle |
|---|---|
| Provisioning Android | Module QR avec payload JSON Android Enterprise |
| Device Owner / Profile Owner | Payload de démonstration et documentation architecturale |
| Work Profile | Exemples conceptuels et diagrammes |
| Managed Configurations | Documentation et schémas prévus |
| CI/CD | Workflows GitHub Actions pour build, lint et tests |

## Module disponible

### Provisioning QR

Le module [`projects/provisioning-qr`](projects/provisioning-qr) génère un QR Code contenant les paramètres de provisioning Android Enterprise, notamment :

- le composant administrateur de l’appareil ;
- les informations Wi-Fi ;
- le nom de l’organisation ;
- les clés standard utilisées par Android Enterprise.

Fonctionnalités principales :

- payload JSON structuré avec `org.json` ;
- génération d’une image QR avec ZXing ;
- interface Android dédiée à la démonstration ;
- cible Android minimale : API 26 ;
- SDK de compilation : API 34.

> Les identifiants Wi-Fi et les composants inclus dans les exemples sont fictifs. Ils doivent être remplacés par des valeurs sécurisées avant toute utilisation en environnement réel.

## Structure du dépôt

```text
AndroidSamples/
├── projects/
│   └── provisioning-qr/       # Module Android intégré à Gradle
├── docs/                      # Architecture, API et diagrammes
├── sources/                   # Espaces réservés pour les couches communes
├── gradle/                    # Configuration Gradle
└── .github/
    ├── workflows/             # CI, lint et sécurité
    └── scripts/               # Automatisation locale et CI
```

## Architecture

```mermaid
flowchart LR
    README[Documentation] --> QR[provisioning-qr]
    QR --> Payload[ProvisioningPayload]
    QR --> Encoder[QrGenerator]
    Encoder --> Bitmap[QR Bitmap]
    QR --> UI[MainActivity]

    Future[Modules Enterprise prévus] -. feuille de route .-> QR
```

Les détails techniques sont disponibles dans la documentation :

- [Architecture globale](docs/architecture/global-architecture.md)
- [Structure du projet](docs/structure.md)
- [Flow de provisioning](docs/architecture/provisioning-flow.md)
- [Politiques Enterprise](docs/architecture/enterprise-policies.md)
- [API Android Enterprise](docs/api/andoid-enterprise-api.md)
- [Documentation détaillée](docs/details-docs.md)

## Prérequis

- Android Studio récent
- JDK 17
- SDK Android 34
- Android 8.0 ou supérieur pour exécuter le module actuel

## Démarrage

1. Clonez le dépôt :

```bash
git clone https://github.com/teremuhamblin/AndroidSamples.git
cd AndroidSamples
```

2. Ouvrez le dossier à la racine dans Android Studio.

3. Attendez la synchronisation Gradle, puis sélectionnez le module `projects:provisioning-qr` ou ouvrez-le comme application.

> Selon la configuration disponible sur votre machine, initialisez ou restaurez le wrapper Gradle avant de lancer les commandes en ligne de commande.

## Validation

Les workflows du dépôt exécutent les validations suivantes :

```bash
./gradlew clean assembleDebug lintDebug testDebugUnitTest
```

Cette commande couvre l’assemblage de l’application, les contrôles Android Lint et les tests unitaires de l’ensemble des modules Gradle intégrés.

## Feuille de route

- [ ] Finaliser l’intégration du wrapper Gradle
- [ ] Ajouter une dépendance ZXing explicite et des tests unitaires
- [ ] Implémenter les démonstrateurs Device Owner et Profile Owner
- [ ] Ajouter un module Work Profile
- [ ] Documenter Managed Configurations et App Restrictions
- [ ] Ajouter des politiques Enterprise de démonstration
- [ ] Automatiser davantage les analyses de sécurité et de qualité

## Sécurité

Consultez [SECURITY.md](.github/SECURITY.md) pour connaître les modalités de signalement d’une vulnérabilité.

Ne déployez pas un QR généré à partir d’informations sensibles sans avoir vérifié :

- les autorisations de l’appareil administrateur ;
- la configuration Wi-Fi ;
- les restrictions réseau ;
- les secrets embarqués dans l’application ;
- les conditions de provisionnement imposées par l’organisation.

## Contribution

Les contributions sont les bienvenues : corrections, documentation, tests et nouveaux démonstrateurs.

Avant toute proposition :

1. Consultez les [directives de contribution](CONTRIBUTING).
2. Créez une branche dédiée.
3. Conservez une modification isolée et documentée.
4. Ajoutez ou ajustez les tests concernés.
5. Ouvrez une Pull Request avec le modèle du dépôt.

## Licence

Ce projet est distribué sous licence [Apache License 2.0](LICENSE).

## Ressources

- [Documentation Android Enterprise](https://developers.google.com/android/work)
- [Android Management API](https://developers.google.com/android/management)
- [Android Zero-Touch Enrollment](https://support.google.com/work/android/answer/7514939)
