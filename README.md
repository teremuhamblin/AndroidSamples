<!-- markdownlint-disable MD033 MD041 -->
<div align="center">

<img width="100%" alt="AndroidSamples banner" src="https://capsule-render.vercel.app/api?type=waving&height=220&color=0:3DDC84,50:7F52FF,100:00B8D4&text=AndroidSamples&fontColor=ffffff&fontSize=60&fontAlignY=38&desc=Android%20Enterprise%20%C2%B7%20Provisioning%20%C2%B7%20Work%20Profile%20%C2%B7%20Kotlin&descAlignY=58&animation=fadeIn">

### 🤖 Android Enterprise · 🛡️ Device Owner · 💼 Work Profile · ⚙️ Provisioning

**Exemples Android Enterprise, profils professionnels et démonstrateurs Kotlin.**

<!-- CI / Qualité -->
[![Android CI](https://img.shields.io/github/actions/workflow/status/teremuhamblin/AndroidSamples/android-ci.yml?branch=main&label=Android%20CI&style=for-the-badge&logo=githubactions&logoColor=white)](https://github.com/teremuhamblin/AndroidSamples/actions/workflows/android-ci.yml)
[![Lint Check](https://img.shields.io/github/actions/workflow/status/teremuhamblin/AndroidSamples/lint-check.yml?branch=main&label=Lint&style=for-the-badge&logo=android&logoColor=white)](https://github.com/teremuhamblin/AndroidSamples/actions/workflows/lint-check.yml)

<!-- Stack -->
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![JDK 17](https://img.shields.io/badge/JDK-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android%20Studio-4285F4?style=for-the-badge&logo=androidstudio&logoColor=white)

<!-- Plateforme -->
![minSdk](https://img.shields.io/badge/minSdk-26-3DDC84?style=flat-square&logo=android&logoColor=white)
![compileSdk](https://img.shields.io/badge/compileSdk-34-00B8D4?style=flat-square&logo=android&logoColor=white)
![Android Enterprise](https://img.shields.io/badge/Android-Enterprise-4285F4?style=flat-square&logo=google&logoColor=white)
![ZXing](https://img.shields.io/badge/QR-ZXing-black?style=flat-square)

<!-- Dépôt -->
[![License](https://img.shields.io/github/license/teremuhamblin/AndroidSamples?style=flat-square&color=blueviolet)](LICENSE)
![Last commit](https://img.shields.io/github/last-commit/teremuhamblin/AndroidSamples?style=flat-square&color=00B8D4)
![Issues](https://img.shields.io/github/issues/teremuhamblin/AndroidSamples?style=flat-square&color=FF5252)
![Pull requests](https://img.shields.io/github/issues-pr/teremuhamblin/AndroidSamples?style=flat-square&color=7F52FF)
![Stars](https://img.shields.io/github/stars/teremuhamblin/AndroidSamples?style=flat-square&color=FFC107)
![Repo size](https://img.shields.io/github/repo-size/teremuhamblin/AndroidSamples?style=flat-square&color=3DDC84)
![Status](https://img.shields.io/badge/status-en%20construction-orange?style=flat-square)

</div>

---

> [!NOTE]
> **AndroidSamples** est une collection de démonstrateurs Android centrée sur Android Enterprise, le provisioning des appareils, les politiques d'administration et les environnements de travail gérés.

> [!WARNING]
> **État du projet : dépôt en construction.** Le module `provisioning-qr` est le premier démonstrateur intégré à Gradle. Les autres dossiers décrits dans la documentation constituent une feuille de route et ne sont pas tous des modules applicatifs disponibles.

---

## 📑 Sommaire

- [🔭 Aperçu](#-aperçu)
- [📦 Module disponible](#-module-disponible)
- [🗂️ Structure du dépôt](#️-structure-du-dépôt)
- [🏗️ Architecture](#️-architecture)
- [🚀 Déploiement et provisioning](#-déploiement-et-provisioning)
- [⚙️ Prérequis](#️-prérequis)
- [🏁 Démarrage](#-démarrage)
- [✅ Validation et CI/CD](#-validation-et-cicd)
- [🧭 Feuille de route](#-feuille-de-route)
- [🔐 Sécurité](#-sécurité)
- [🤝 Contribution](#-contribution)
- [📜 Licence](#-licence)
- [📚 Ressources](#-ressources)

> [!TIP]
> GitHub génère aussi un sommaire automatique via l'icône ☰ en haut à droite du fichier. Les liens ci-dessus restent fonctionnels hors GitHub si les ancres sont conservées.

---

## 🔭 Aperçu

| Domaine | Couverture actuelle | Statut |
|---|---|---|
| 📲 Provisioning Android | Module QR avec payload JSON Android Enterprise | 🟢 Disponible |
| 🛡️ Device Owner / Profile Owner | Payload de démonstration et documentation architecturale | 🟡 Partiel |
| 💼 Work Profile | Exemples conceptuels et diagrammes | 🟡 Conceptuel |
| 🧩 Managed Configurations | Documentation et schémas prévus | 🔵 Planifié |
| 🔄 CI/CD | Workflows GitHub Actions pour build, lint et tests | 🟢 Actif |

---

## 📦 Module disponible

### 📲 Provisioning QR

Le module [`projects/provisioning-qr`](projects/provisioning-qr) génère un QR Code contenant les paramètres de provisioning Android Enterprise, notamment :

- 🛡️ le composant administrateur de l'appareil ;
- 📶 les informations Wi-Fi ;
- 🏢 le nom de l'organisation ;
- 🔑 les clés standard utilisées par Android Enterprise.

**Fonctionnalités principales**

- 🧾 payload JSON structuré avec `org.json` ;
- 🔳 génération d'une image QR avec ZXing ;
- 📱 interface Android dédiée à la démonstration ;
- 🎯 cible Android minimale : **API 26** ;
- 🧱 SDK de compilation : **API 34**.

> [!CAUTION]
> Les identifiants Wi-Fi et les composants inclus dans les exemples sont **fictifs**. Remplacez-les par des valeurs sécurisées avant toute utilisation en environnement réel.

---

## 🗂️ Structure du dépôt

```text
AndroidSamples/
├── 📱 projects/
│   └── provisioning-qr/       # Module Android intégré à Gradle
├── 📚 docs/                   # Architecture, API et diagrammes
├── 🧩 sources/                # Espaces réservés pour les couches communes
├── 🐘 gradle/                 # Configuration Gradle
└── 🤖 .github/
    ├── workflows/             # CI, lint et sécurité
    └── scripts/               # Automatisation locale et CI
```

---

## 🏗️ Architecture

### Vue d'ensemble

```mermaid
%%{init: {
  "theme": "base",
  "themeVariables": {
    "background": "#0D1117",
    "primaryColor": "#161B22",
    "primaryTextColor": "#E6EDF3",
    "primaryBorderColor": "#3DDC84",
    "lineColor": "#00B8D4",
    "secondaryColor": "#1F2937",
    "tertiaryColor": "#0D1117",
    "fontFamily": "Inter, Segoe UI, sans-serif"
  },
  "flowchart": { "curve": "basis" }
}}%%
flowchart LR
    DOC["📚 Documentation"] --> QR

    subgraph APP["📱 provisioning-qr"]
        direction LR
        QR["🧩 Module"] --> PAY["🧾 ProvisioningPayload"]
        QR --> ENC["🔳 QrGenerator"]
        ENC --> BMP["🖼️ QR Bitmap"]
        QR --> UI["🖥️ MainActivity"]
    end

    FUT["🛡️ Modules Enterprise prévus"] -. feuille de route .-> QR

    classDef done fill:#0F2A1D,stroke:#3DDC84,stroke-width:2px,color:#E6EDF3;
    classDef plan fill:#1E1B3A,stroke:#7F52FF,stroke-width:2px,stroke-dasharray:5 3,color:#E6EDF3;
    classDef docs fill:#0B2530,stroke:#00B8D4,stroke-width:2px,color:#E6EDF3;
    class QR,PAY,ENC,BMP,UI done;
    class FUT plan;
    class DOC docs;
```

### Architecture cible en couches

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#7F52FF","lineColor":"#3DDC84","background":"#0D1117"}}}%%
flowchart TB
    P["📱 projects/ · Démonstrateurs"]
    E["🛡️ sources/enterprise · DO / PO / Provisioning"]
    C["⚙️ sources/core · Base, permissions, logging"]
    U["🧰 sources/utils · JSON, réseau, crypto, fichiers"]
    P --> E --> C
    E --> U
    P --> C

    style P fill:#0F2A1D,stroke:#3DDC84,color:#E6EDF3
    style E fill:#1E1B3A,stroke:#7F52FF,color:#E6EDF3
    style C fill:#0B2530,stroke:#00B8D4,color:#E6EDF3
    style U fill:#2A1F0B,stroke:#FFC107,color:#E6EDF3
```

## 🏗️ Architecture

> [!NOTE]
> Cette section distingue ce qui est **🟢 implémenté** (module `provisioning-qr`) de ce qui est **🟣 cible** (couches `sources/`, modules Enterprise). Les éléments cibles décrivent l'architecture visée et ne sont pas encore des modules Gradle.

### 🎯 Principes directeurs

| Principe | Description |
|---|---|
| 🧩 Modularité | Un démonstrateur = un module Gradle autonome dans `projects/` |
| ♻️ Mutualisation | Le code commun est centralisé dans `sources/` pour éviter la duplication |
| 🛡️ Isolation Enterprise | Toute la logique Android Enterprise est regroupée dans une seule couche |
| 🧪 Testabilité | Logique métier séparée de l'UI (payload et encodage testables sans appareil) |
| 🔐 Sécurité par défaut | Valeurs d'exemple fictives, aucun secret embarqué |

### 🧱 Couches et dépendances

```mermaid
%%{init: {
  "theme": "base",
  "themeVariables": {
    "background": "#0D1117",
    "primaryColor": "#161B22",
    "primaryTextColor": "#E6EDF3",
    "primaryBorderColor": "#3DDC84",
    "lineColor": "#00B8D4",
    "fontFamily": "Inter, Segoe UI, sans-serif"
  }
}}%%
flowchart TB
    subgraph L1["📱 Couche Application · projects/"]
        PQR["🟢 provisioning-qr"]
        DO["🟣 device-owner-demo"]
        PO["🟣 profile-owner-demo"]
        WP["🟣 work-profile-demo"]
    end

    subgraph L2["🛡️ Couche Enterprise · sources/enterprise"]
        RCV["DeviceAdminReceiver"]
        POL["Policies DO / PO"]
        PRV["Provisioning helpers"]
    end

    subgraph L3["⚙️ Couche Core · sources/core"]
        BASE["BaseActivity / BaseFragment"]
        PERM["Permissions"]
        LOG["Logging"]
    end

    subgraph L4["🧰 Couche Utils · sources/utils"]
        JSON["JSON"]
        NET["Réseau"]
        CRY["Crypto"]
        FS["Fichiers"]
    end

    L1 --> L2
    L1 --> L3
    L2 --> L3
    L2 --> L4
    L3 --> L4

    classDef done fill:#0F2A1D,stroke:#3DDC84,stroke-width:2px,color:#E6EDF3;
    classDef plan fill:#1E1B3A,stroke:#7F52FF,stroke-width:2px,stroke-dasharray:5 3,color:#E6EDF3;
    class PQR done;
    class DO,PO,WP,RCV,POL,PRV,BASE,PERM,LOG,JSON,NET,CRY,FS plan;
```

**Règle de dépendance** : les flèches vont toujours vers le bas. Une couche ne connaît jamais celles qui sont au-dessus d'elle, et `utils/` ne dépend d'aucune autre couche du projet.

### 🔬 Module provisioning-qr

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#00B8D4","lineColor":"#3DDC84","background":"#0D1117"}}}%%
flowchart LR
    U(["🧑‍💼 Utilisateur"]) --> UI["🖥️ MainActivity"]
    UI -->|"paramètres"| PAY["🧾 ProvisioningPayload<br/>org.json"]
    PAY -->|"JSON"| GEN["🔳 QrGenerator<br/>ZXing"]
    GEN -->|"Bitmap"| UI
    UI --> OUT(["📲 QR affiché"])

    style UI fill:#0F2A1D,stroke:#3DDC84,color:#E6EDF3
    style PAY fill:#0B2530,stroke:#00B8D4,color:#E6EDF3
    style GEN fill:#1E1B3A,stroke:#7F52FF,color:#E6EDF3
```

| Composant | Rôle | Technologie |
|---|---|---|
| 🖥️ `MainActivity` | Interface de démonstration, affichage du QR | Android SDK |
| 🧾 `ProvisioningPayload` | Construction du JSON de provisioning Android Enterprise | `org.json` |
| 🔳 `QrGenerator` | Encodage du payload en image QR | ZXing |

**Paramètres couverts par le payload** : composant administrateur, Wi-Fi, nom de l'organisation et clés standard Android Enterprise.

### 🧬 Modèle de classes

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#7F52FF","lineColor":"#00B8D4","background":"#0D1117"}}}%%
classDiagram
    direction LR
    class MainActivity {
        +onCreate()
    }
    class ProvisioningPayload {
        +toJson() String
    }
    class QrGenerator {
        +generate(content) Bitmap
    }
    MainActivity --> ProvisioningPayload : construit
    MainActivity --> QrGenerator : utilise
    QrGenerator ..> ProvisioningPayload : encode le JSON
```

> [!TIP]
> Les signatures sont indicatives. Alignez-les avec les noms réels du code (`toJson`, `generate`, etc.).

### 🛡️ Modèle Enterprise cible

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#FFC107","lineColor":"#3DDC84","background":"#0D1117"}}}%%
stateDiagram-v2
    [*] --> NonGéré
    NonGéré --> Provisioning : scan du QR / intent
    Provisioning --> DeviceOwner : appareil entier
    Provisioning --> ProfileOwner : profil professionnel
    DeviceOwner --> Policies : application des règles
    ProfileOwner --> Policies
    Policies --> Conforme
    Conforme --> [*]
```

| Mode | Périmètre | Usage typique |
|---|---|---|
| 🏢 Device Owner (DO) | Appareil entier | Appareil d'entreprise dédié |
| 💼 Profile Owner (PO) | Profil professionnel uniquement | BYOD, séparation pro/perso |

### 📐 Décisions d'architecture

| # | Décision | Justification |
|---|---|---|
| 1 | Modules Gradle indépendants par démonstrateur | Compilation et tests isolés |
| 2 | `org.json` pour le payload | Disponible dans le SDK Android, aucune dépendance ajoutée |
| 3 | ZXing pour l'encodage QR | Bibliothèque éprouvée et largement utilisée |
| 4 | `minSdk` 26, `compileSdk` 34 | Compatibilité Android 8.0+ avec les API récentes |
| 5 | Couches `sources/` en feuille de route | Éviter la duplication quand les modules DO/PO/Work Profile arriveront |

### 📚 Documentation associée

- 🌐 [Architecture globale](docs/architecture/global-architecture.md)
- 🔄 [Flow de provisioning](docs/architecture/provisioning-flow.md)
- 🛡️ [Politiques Enterprise](docs/architecture/enterprise-policies.md)

> [!NOTE]
> Les couches `sources/` sont des espaces réservés : elles décrivent l'architecture visée, pas encore des modules Gradle intégrés.

### Documentation détaillée

- 🌐 [Architecture globale](docs/architecture/global-architecture.md)
- 🗺️ [Structure du projet](docs/structure.md)
- 🔄 [Flow de provisioning](docs/architecture/provisioning-flow.md)
- 🛡️ [Politiques Enterprise](docs/architecture/enterprise-policies.md)
- 🤖 [API Android Enterprise](docs/api/andoid-enterprise-api.md)
- 📖 [Documentation détaillée](docs/details-docs.md)

---

## 🚀 Déploiement et provisioning

```mermaid
%%{init: {"theme":"base","themeVariables":{"actorBkg":"#161B22","actorBorder":"#3DDC84","actorTextColor":"#E6EDF3","signalColor":"#00B8D4","signalTextColor":"#E6EDF3","noteBkgColor":"#1E1B3A","noteTextColor":"#E6EDF3","noteBorderColor":"#7F52FF","sequenceNumberColor":"#0D1117","background":"#0D1117"}}}%%
sequenceDiagram
    autonumber
    actor Admin as 🧑‍💼 Admin IT
    participant App as 📱 provisioning-qr
    participant Gen as 🔳 QrGenerator
    participant Dev as 📲 Appareil neuf

    Admin->>App: Renseigne organisation et Wi-Fi
    App->>App: Construit le ProvisioningPayload (JSON)
    App->>Gen: encode(payload)
    Gen-->>App: QR Bitmap
    Admin->>Dev: Présente le QR Code à l'écran d'accueil
    Dev->>Dev: Lit les paramètres Android Enterprise
    Note over Dev: Provisioning Device Owner selon le payload
```

| Étape | Action | Point de contrôle |
|---|---|---|
| 1️⃣ Préparation | Définir le composant admin, le Wi-Fi et l'organisation | Valeurs non fictives |
| 2️⃣ Génération | Produire le payload JSON puis le QR | Payload validé |
| 3️⃣ Enrôlement | Scanner le QR sur un appareil réinitialisé | Conditions de l'organisation respectées |
| 4️⃣ Contrôle | Vérifier le statut DO/PO et les policies | Policies appliquées |

---

## ⚙️ Prérequis

| Outil | Version |
|---|---|
| 🧰 Android Studio | Version récente |
| ☕ JDK | 17 |
| 🤖 SDK Android | 34 |
| 📱 Appareil / émulateur | Android 8.0 (API 26) ou supérieur |

---

## 🏁 Démarrage

**1. Cloner le dépôt**

```bash
git clone https://github.com/teremuhamblin/AndroidSamples.git
cd AndroidSamples
```

**2. Ouvrir le projet** : ouvrez le dossier racine dans Android Studio.

**3. Synchroniser** : attendez la synchronisation Gradle, puis sélectionnez le module `projects:provisioning-qr` ou ouvrez-le comme application.

> [!TIP]
> Selon votre configuration locale, initialisez ou restaurez le wrapper Gradle avant de lancer les commandes en ligne de commande.

---

## ✅ Validation et CI/CD

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#00B8D4","lineColor":"#3DDC84","background":"#0D1117"}}}%%
flowchart LR
    A["⬆️ Push / PR"] --> B["🧹 clean"]
    B --> C["🏗️ assembleDebug"]
    C --> D["🔍 lintDebug"]
    D --> E["🧪 testDebugUnitTest"]
    E --> F{"✅ Succès ?"}
    F -- oui --> G["🟢 Merge possible"]
    F -- non --> H["🔴 Correction requise"]

    style G fill:#0F2A1D,stroke:#3DDC84,color:#E6EDF3
    style H fill:#3A1212,stroke:#FF5252,color:#E6EDF3
```

Commande exécutée par les workflows :

```bash
./gradlew clean assembleDebug lintDebug testDebugUnitTest
```

Elle couvre l'assemblage de l'application, les contrôles Android Lint et les tests unitaires de l'ensemble des modules Gradle intégrés.

---

## 🧭 Feuille de route

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#7F52FF","lineColor":"#00B8D4","background":"#0D1117"}}}%%
flowchart LR
    R1["🐘 Wrapper Gradle"] --> R2["🔳 ZXing + tests"]
    R2 --> R3["🛡️ Device Owner / Profile Owner"]
    R3 --> R4["💼 Module Work Profile"]
    R4 --> R5["🧩 Managed Configurations"]
    R5 --> R6["📜 Politiques Enterprise"]
    R6 --> R7["🔐 Sécurité et qualité automatisées"]

    style R1 fill:#2A1F0B,stroke:#FFC107,color:#E6EDF3
    style R2 fill:#2A1F0B,stroke:#FFC107,color:#E6EDF3
    style R3 fill:#1E1B3A,stroke:#7F52FF,color:#E6EDF3
    style R4 fill:#1E1B3A,stroke:#7F52FF,color:#E6EDF3
    style R5 fill:#0B2530,stroke:#00B8D4,color:#E6EDF3
    style R6 fill:#0B2530,stroke:#00B8D4,color:#E6EDF3
    style R7 fill:#0B2530,stroke:#00B8D4,color:#E6EDF3
```

- [ ] 🐘 Finaliser l'intégration du wrapper Gradle
- [ ] 🔳 Ajouter une dépendance ZXing explicite et des tests unitaires
- [ ] 🛡️ Implémenter les démonstrateurs Device Owner et Profile Owner
- [ ] 💼 Ajouter un module Work Profile
- [ ] 🧩 Documenter Managed Configurations et App Restrictions
- [ ] 📜 Ajouter des politiques Enterprise de démonstration
- [ ] 🔐 Automatiser davantage les analyses de sécurité et de qualité

---

## 🔐 Sécurité

Consultez [SECURITY.md](.github/SECURITY.md) pour connaître les modalités de signalement d'une vulnérabilité.

> [!IMPORTANT]
> Ne déployez pas un QR généré à partir d'informations sensibles sans avoir vérifié :
>
> - 🛡️ les autorisations de l'appareil administrateur ;
> - 📶 la configuration Wi-Fi ;
> - 🌐 les restrictions réseau ;
> - 🔑 les secrets embarqués dans l'application ;
> - 🏢 les conditions de provisionnement imposées par l'organisation.

---

## 🤝 Contribution

Les contributions sont les bienvenues : corrections, documentation, tests et nouveaux démonstrateurs.

1. 📖 Consultez les [directives de contribution](CONTRIBUTING).
2. 🌿 Créez une branche dédiée.
3. 🎯 Conservez une modification isolée et documentée.
4. 🧪 Ajoutez ou ajustez les tests concernés.
5. 🔀 Ouvrez une Pull Request avec le modèle du dépôt.

---

## 📜 Licence

Ce projet est distribué sous licence [Apache License 2.0](LICENSE).

---

## 📚 Ressources

| Ressource | Lien |
|---|---|
| 🤖 Documentation Android Enterprise | [developers.google.com/android/work](https://developers.google.com/android/work) |
| ☁️ Android Management API | [developers.google.com/android/management](https://developers.google.com/android/management) |
| 📦 Android Zero-Touch Enrollment | [support.google.com/work/android/answer/7514939](https://support.google.com/work/android/answer/7514939) |

<div align="center">

<img width="100%" alt="footer" src="https://capsule-render.vercel.app/api?type=waving&height=100&color=0:00B8D4,50:7F52FF,100:3DDC84&section=footer">

**Made with 💚 Kotlin · 🤖 Android · 🛡️ Enterprise**

</div>
