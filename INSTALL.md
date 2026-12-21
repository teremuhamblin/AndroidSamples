## ⚙️ Prérequis et installation

### 🧰 Prérequis

| Outil | Version | Rôle |
|---|---|---|
| 🧰 Android Studio | Version récente | IDE et gestion du SDK |
| ☕ JDK | **17** | Compilation Gradle et Kotlin |
| 🤖 SDK Android | **34** (`compileSdk`) | Compilation du module |
| 📱 Appareil ou émulateur | **Android 8.0 (API 26)** minimum (`minSdk`) | Exécution du démonstrateur |
| 🔀 Git | Récent | Clonage du dépôt |
| 🐘 Gradle | Via le wrapper (`gradlew`) | Build en ligne de commande |

**Optionnel**

- 🔌 **ADB** (Android Debug Bridge), inclus dans les *platform-tools* du SDK, pour installer l'APK et tester le provisioning.
- 📲 Un appareil de test **réinitialisé** (ou un émulateur) pour essayer un provisioning Android Enterprise.

> [!IMPORTANT]
> Utilisez un appareil ou un émulateur dédié aux tests. Un provisioning Device Owner impose en général un appareil neuf ou réinitialisé, sans compte configuré.

**Vérifier son environnement**

```bash
java -version      # doit afficher 17.x
git --version
adb --version      # optionnel
```

### 📥 Installation

```mermaid
%%{init: {"theme":"base","themeVariables":{"primaryColor":"#161B22","primaryTextColor":"#E6EDF3","primaryBorderColor":"#3DDC84","lineColor":"#00B8D4","background":"#0D1117"}}}%%
flowchart LR
    A["🔀 git clone"] --> B["🧰 Ouvrir dans Android Studio"]
    B --> C["🐘 Sync Gradle"]
    C --> D["🏗️ Build"]
    D --> E["▶️ Run sur appareil / émulateur"]

    style A fill:#0B2530,stroke:#00B8D4,color:#E6EDF3
    style B fill:#0B2530,stroke:#00B8D4,color:#E6EDF3
    style C fill:#1E1B3A,stroke:#7F52FF,color:#E6EDF3
    style D fill:#1E1B3A,stroke:#7F52FF,color:#E6EDF3
    style E fill:#0F2A1D,stroke:#3DDC84,color:#E6EDF3
```

**1. Cloner le dépôt**

```bash
git clone https://github.com/teremuhamblin/AndroidSamples.git
cd AndroidSamples
```

**2. Configurer le JDK 17** dans Android Studio : *Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK*, puis choisir un JDK 17.

**3. Installer le SDK 34** via *Settings → Languages & Frameworks → Android SDK*, onglet *SDK Platforms*, en cochant **Android 14 (API 34)**.

**4. Ouvrir le projet** : ouvrez le dossier racine `AndroidSamples/` dans Android Studio et attendez la fin de la synchronisation Gradle.

**5. Initialiser le wrapper Gradle** si `gradlew` est absent (voir la feuille de route) :

```bash
gradle wrapper
```

> [!NOTE]
> Cette commande exige une installation locale de Gradle. Une fois le wrapper généré, utilisez uniquement `./gradlew` (Linux, macOS) ou `gradlew.bat` (Windows).

### ▶️ Lancer le module

**Depuis Android Studio**

1. Sélectionnez la configuration `projects:provisioning-qr`.
2. Choisissez un appareil connecté ou un émulateur API 26 ou supérieur.
3. Cliquez sur **Run ▶️**.

**En ligne de commande**

```bash
# Compiler l'APK debug
./gradlew :projects:provisioning-qr:assembleDebug

# Compiler et installer sur l'appareil connecté
./gradlew :projects:provisioning-qr:installDebug

# Vérification complète (identique à la CI)
./gradlew clean assembleDebug lintDebug testDebugUnitTest
```

**Vérifier la connexion de l'appareil**

```bash
adb devices
```

### 🛠️ Dépannage

| Symptôme | Cause probable | Solution |
|---|---|---|
| ❌ `Unsupported class file major version` | Mauvais JDK | Sélectionner le JDK 17 dans les réglages Gradle |
| ❌ `SDK location not found` | SDK non configuré | Créer `local.properties` avec `sdk.dir=/chemin/vers/Android/Sdk` |
| ❌ `Failed to find target with hash string 'android-34'` | SDK 34 absent | Installer Android 14 (API 34) via le SDK Manager |
| ❌ `gradlew: command not found` | Wrapper absent | Exécuter `gradle wrapper`, puis `chmod +x gradlew` |
| ❌ `INSTALL_FAILED_OLDER_SDK` | Appareil sous Android 8.0 | Utiliser un appareil API 26 ou supérieur |
| ⚠️ Appareil non listé par `adb devices` | Débogage USB désactivé | Activer les *Options pour les développeurs* puis le *Débogage USB* |

> [!TIP]
> Pour un premier essai, créez un émulateur *Pixel* avec une image système **API 34** depuis le Device Manager d'Android Studio.
