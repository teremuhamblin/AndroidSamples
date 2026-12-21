## 🧪 Tests et CI/CD

[![Android CI](https://img.shields.io/github/actions/workflow/status/teremuhamblin/AndroidSamples/android-ci.yml?branch=main&label=Android%20CI&style=flat-square&logo=githubactions&logoColor=white)](https://github.com/teremuhamblin/AndroidSamples/actions/workflows/android-ci.yml)
[![Lint](https://img.shields.io/github/actions/workflow/status/teremuhamblin/AndroidSamples/lint-check.yml?branch=main&label=Lint&style=flat-square&logo=android&logoColor=white)](https://github.com/teremuhamblin/AndroidSamples/actions/workflows/lint-check.yml)

### 🧪 Stratégie de tests

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#3DDC84","lineColor":"#00B8D4","background":"#0D1117"}}}%%
flowchart TB
    L["🔍 Lint · analyse statique"] --> U["🧪 Tests unitaires · JVM"]
    U --> I["📱 Tests instrumentés · appareil"]

    style L fill:#0F2A1D,stroke:#3DDC84,color:#E6EDF3
    style U fill:#0F2A1D,stroke:#3DDC84,color:#E6EDF3
    style I fill:#1E1B3A,stroke:#7F52FF,stroke-dasharray:5 3,color:#E6EDF3
```

| Niveau | Outil | Portée | Statut |
|---|---|---|---|
| 🔍 Analyse statique | Android Lint (`lintDebug`) | Tous les modules | 🟢 En CI |
| 🧪 Tests unitaires | JUnit (`testDebugUnitTest`) | Logique métier : payload, encodage | 🟢 En CI |
| 📱 Tests instrumentés | AndroidX Test | UI et API Enterprise sur appareil | 🟣 Planifié |

**Cibles prioritaires pour `provisioning-qr`**

- 🧾 `ProvisioningPayload` : présence et valeur des clés Android Enterprise dans le JSON.
- 🔳 `QrGenerator` : dimensions du bitmap et gestion d'un contenu vide ou invalide.

> [!WARNING]
> Dans un test unitaire JVM, les classes de `org.json` fournies par l'Android SDK sont des stubs. Ajoutez la bibliothèque réelle en dépendance de test :
>
> ```kotlin
> dependencies {
>     testImplementation("junit:junit:4.13.2")
>     testImplementation("org.json:json:20240303")
> }
> ```
>
> Alignez ces versions avec celles de votre catalogue Gradle.

**Exemple de test unitaire** (à adapter aux noms réels de vos classes)

```kotlin
class ProvisioningPayloadTest {

    @Test
    fun `le payload contient le composant administrateur`() {
        val json = ProvisioningPayload(
            adminComponent = "com.example/.AdminReceiver",
            organization = "ACME"
        ).toJson()

        assertTrue(json.contains("com.example/.AdminReceiver"))
    }
}
```

### ▶️ Exécuter les tests

```bash
# Tests unitaires de tout le projet
./gradlew testDebugUnitTest

# Tests d'un seul module
./gradlew :projects:provisioning-qr:testDebugUnitTest

# Lint
./gradlew lintDebug

# Pipeline complet (identique à la CI)
./gradlew clean assembleDebug lintDebug testDebugUnitTest
```

**Rapports générés**

| Rapport | Emplacement |
|---|---|
| 🧪 Tests unitaires | `build/reports/tests/testDebugUnitTest/index.html` |
| 🔍 Lint | `build/reports/lint-results-debug.html` |

Dans un module, ces chemins sont préfixés par le dossier du module, par exemple `projects/provisioning-qr/`.

### 🔄 Pipeline CI/CD

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#00B8D4","lineColor":"#3DDC84","background":"#0D1117"}}}%%
flowchart LR
    T["⬆️ Push / Pull Request"] --> S["📥 Checkout"]
    S --> J["☕ Setup JDK 17"]
    J --> G["🐘 Cache Gradle"]
    G --> B["🏗️ assembleDebug"]
    B --> LI["🔍 lintDebug"]
    LI --> UT["🧪 testDebugUnitTest"]
    UT --> R{"✅ Tout est vert ?"}
    R -- oui --> OK["🟢 Merge autorisé"]
    R -- non --> KO["🔴 Correction requise"]

    style OK fill:#0F2A1D,stroke:#3DDC84,color:#E6EDF3
    style KO fill:#3A1212,stroke:#FF5252,color:#E6EDF3
```

### 📄 Workflows

| Workflow | Fichier | Rôle |
|---|---|---|
| 🤖 Android CI | `.github/workflows/android-ci.yml` | Build, lint et tests unitaires |
| 🔍 Lint Check | `.github/workflows/lint-check.yml` | Contrôle Android Lint |
| 🛡️ Sécurité | `.github/workflows/` | Analyses de sécurité |
| 🧰 Scripts | `.github/scripts/` | Automatisation locale et CI |

**Exemple de référence** pour un workflow de build Android :

```yaml
name: Android CI

on:
  push:
    branches: [main]
  pull_request:

concurrency:
  group: ${{ github.workflow }}-${{ github.ref }}
  cancel-in-progress: true

jobs:
  build:
    runs-on: ubuntu-latest
    timeout-minutes: 30
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 17

      - uses: gradle/actions/setup-gradle@v4

      - name: Build, lint et tests
        run: ./gradlew clean assembleDebug lintDebug testDebugUnitTest

      - name: Publier les rapports
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: reports
          path: |
            **/build/reports/
          retention-days: 7
```

> [!NOTE]
> Cet exemple illustre le principe. Vos workflows réels dans `.github/workflows/` font foi. Comparez-les avec ce modèle pour y ajouter le cache Gradle, la gestion de concurrence ou la publication des rapports.

### 🛡️ Protection de branche

Pour que la CI soit réellement bloquante, configurez la branche `main` dans *Settings → Branches → Branch protection rules* :

- ✅ **Require a pull request before merging**
- ✅ **Require status checks to pass** (sélectionner `Android CI` et `Lint Check`)
- ✅ **Require branches to be up to date before merging**
- ✅ **Do not allow bypassing the above settings** (optionnel)

> [!TIP]
> Un fichier `.github/dependabot.yml` permet de maintenir à jour les dépendances Gradle et les actions GitHub.
