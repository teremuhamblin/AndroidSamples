## 🏷️ Gestion des versions

![SemVer](https://img.shields.io/badge/SemVer-2.0.0-3DDC84?style=flat-square)
![Conventional Commits](https://img.shields.io/badge/Conventional%20Commits-1.0.0-7F52FF?style=flat-square)
![Keep a Changelog](https://img.shields.io/badge/Changelog-Keep%20a%20Changelog-00B8D4?style=flat-square)

### 📐 Versionnage sémantique

Le projet suit le [Semantic Versioning](https://semver.org/lang/fr/) : `MAJEUR.MINEUR.CORRECTIF`.

| Segment | Quand l'incrémenter | Exemple |
|---|---|---|
| 🔴 **MAJEUR** | Changement incompatible (API, structure de module, `minSdk`) | `1.0.0 → 2.0.0` |
| 🟣 **MINEUR** | Nouveau démonstrateur ou fonctionnalité compatible | `1.0.0 → 1.1.0` |
| 🟢 **CORRECTIF** | Correction de bug, documentation, dépendances | `1.0.0 → 1.0.1` |

**Pré-versions** : `1.1.0-alpha.1`, `1.1.0-beta.1`, `1.1.0-rc.1`.

> [!NOTE]
> Tant que le dépôt est « en construction », une version `0.y.z` est appropriée : l'API n'est pas considérée comme stable.

### 🌿 Stratégie de branches

```mermaid
%%{init: {"theme":"base","themeVariables":{"background":"#0D1117","primaryColor":"#161B22","primaryTextColor":"#E6EDF3","lineColor":"#00B8D4","git0":"#3DDC84","git1":"#7F52FF","git2":"#FFC107","gitBranchLabel0":"#0D1117","gitBranchLabel1":"#E6EDF3","gitBranchLabel2":"#0D1117"}}}%%
gitGraph
    commit id: "init"
    branch feature/work-profile
    checkout feature/work-profile
    commit id: "feat: module"
    commit id: "test: unit"
    checkout main
    merge feature/work-profile id: "PR #1"
    commit id: "v0.2.0" tag: "v0.2.0"
    branch fix/qr-size
    checkout fix/qr-size
    commit id: "fix: bitmap"
    checkout main
    merge fix/qr-size id: "PR #2"
    commit id: "v0.2.1" tag: "v0.2.1"
```

| Branche | Rôle |
|---|---|
| 🟢 `main` | Code stable, protégé, base des releases |
| 🟣 `feature/<nom>` | Nouvelle fonctionnalité ou démonstrateur |
| 🟡 `fix/<nom>` | Correction de bug |
| 📚 `docs/<nom>` | Documentation seule |

### 💬 Convention de commits

Le projet adopte [Conventional Commits](https://www.conventionalcommits.org/fr/v1.0.0/) : `type(portée): description`.

| Type | Usage | Impact version |
|---|---|---|
| ✨ `feat` | Nouvelle fonctionnalité | MINEUR |
| 🐛 `fix` | Correction de bug | CORRECTIF |
| 📚 `docs` | Documentation | aucun |
| ♻️ `refactor` | Refactorisation sans changement de comportement | aucun |
| 🧪 `test` | Ajout ou modification de tests | aucun |
| 🤖 `ci` | Workflows et scripts | aucun |
| 🔧 `chore` | Maintenance, dépendances | aucun |
| 💥 `feat!` ou `BREAKING CHANGE:` | Changement incompatible | MAJEUR |

```text
feat(provisioning-qr): ajouter la clé de fuseau horaire au payload
fix(qr): corriger la taille du bitmap sur les petits écrans
docs(readme): ajouter la section sur les versions
```

### 📦 Versions dans Gradle

**Catalogue de versions** (`gradle/libs.versions.toml`) pour centraliser les dépendances :

```toml
[versions]
kotlin = "x.y.z"
zxing  = "x.y.z"
junit  = "x.y.z"

[libraries]
zxing-core = { module = "com.google.zxing:core", version.ref = "zxing" }
junit      = { module = "junit:junit", version.ref = "junit" }
```

**Version de l'application** (`gradle.properties` à la racine) :

```properties
VERSION_NAME=0.1.0
VERSION_CODE=100
```

**Lecture dans le module** (`projects/provisioning-qr/build.gradle.kts`) :

```kotlin
android {
    defaultConfig {
        versionName = providers.gradleProperty("VERSION_NAME").get()
        versionCode = providers.gradleProperty("VERSION_CODE").get().toInt()
    }
}
```

| Champ | Rôle | Règle |
|---|---|---|
| 🏷️ `versionName` | Version visible (`0.1.0`) | Suit SemVer |
| 🔢 `versionCode` | Entier croissant | Doit augmenter à chaque release |

> [!TIP]
> Formule de `versionCode` courante : `MAJEUR × 10000 + MINEUR × 100 + CORRECTIF`. Pour `1.2.3`, cela donne `10203`.

### 🚀 Processus de release

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#3DDC84","lineColor":"#00B8D4","background":"#0D1117"}}}%%
flowchart LR
    A["✅ CI verte sur main"] --> B["🔢 Mise à jour VERSION_NAME / VERSION_CODE"]
    B --> C["📝 Mise à jour CHANGELOG.md"]
    C --> D["🏷️ Tag vX.Y.Z"]
    D --> E["🤖 Workflow release"]
    E --> F["📦 GitHub Release + APK"]

    style A fill:#0F2A1D,stroke:#3DDC84,color:#E6EDF3
    style D fill:#1E1B3A,stroke:#7F52FF,color:#E6EDF3
    style F fill:#0B2530,stroke:#00B8D4,color:#E6EDF3
```

**Étapes manuelles**

```bash
# 1. S'assurer d'être à jour sur main
git checkout main && git pull

# 2. Modifier VERSION_NAME, VERSION_CODE et CHANGELOG.md, puis commiter
git commit -am "chore(release): v0.2.0"

# 3. Créer et pousser le tag annoté
git tag -a v0.2.0 -m "Release v0.2.0"
git push origin main --tags
```

**Workflow de release** (exemple de référence, `.github/workflows/release.yml`) :

```yaml
name: Release

on:
  push:
    tags: ["v*.*.*"]

permissions:
  contents: write

jobs:
  release:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 17

      - uses: gradle/actions/setup-gradle@v4

      - name: Build
        run: ./gradlew :projects:provisioning-qr:assembleDebug

      - name: Créer la release GitHub
        uses: softprops/action-gh-release@v2
        with:
          generate_release_notes: true
          files: projects/provisioning-qr/build/outputs/apk/debug/*.apk
```

> [!CAUTION]
> Cet exemple publie un APK **debug**, adapté à des démonstrateurs. Ne publiez jamais d'APK signé avec une clé de production sans passer par les secrets GitHub, et ne commitez jamais de keystore.

### 📝 Changelog

Les changements sont consignés dans `CHANGELOG.md` selon [Keep a Changelog](https://keepachangelog.com/fr/1.1.0/).

```markdown
# Changelog

## [Non publié]

## [0.2.0] - 2026-12-21
### Ajouté
- Module Work Profile de démonstration.

### Modifié
- Mise à jour de la documentation d'architecture.

### Corrigé
- Taille du bitmap QR sur les petits écrans.
```

| Rubrique | Contenu |
|---|---|
| ➕ Ajouté | Nouvelles fonctionnalités |
| 🔄 Modifié | Changements de comportement |
| ⚠️ Déprécié | Fonctions bientôt retirées |
| ➖ Retiré | Fonctions supprimées |
| 🐛 Corrigé | Corrections de bugs |
| 🔐 Sécurité | Correctifs de vulnérabilités |
