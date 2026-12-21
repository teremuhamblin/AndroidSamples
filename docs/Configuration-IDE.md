## 🧑‍💻 Configuration de l'IDE

> [!NOTE]
> Ces réglages ciblent **Android Studio**. Les réglages marqués *optionnel* ne sont pas imposés par le dépôt.

### 🧰 Réglages essentiels

| Réglage | Chemin dans Android Studio | Valeur |
|---|---|---|
| ☕ Gradle JDK | *Settings → Build Tools → Gradle* | **JDK 17** |
| 🤖 SDK Android | *Settings → Languages & Frameworks → Android SDK* | **API 34** installée |
| 🐘 Gradle | *Settings → Build Tools → Gradle* | Utiliser le **Gradle wrapper** |
| 🔄 Sync automatique | *Settings → Build Tools → Gradle* | Activée |
| 💾 Encodage | *Settings → Editor → File Encodings* | **UTF-8** |
| ↩️ Fin de ligne | *Settings → Editor → Code Style* | **LF** (`\n`) |

### 🔌 Plugins recommandés

| Plugin | Usage | Statut |
|---|---|---|
| 🟣 Kotlin | Langage principal du projet | Inclus |
| 🤖 Android | Outils Android et Lint | Inclus |
| 📝 Markdown | Prévisualisation des README et de `docs/` | Inclus |
| 🧜 Mermaid | Rendu des diagrammes dans l'IDE | Optionnel |
| 🧹 ktlint ou Detekt | Analyse statique et formatage Kotlin | Optionnel |
| 🔍 .ignore | Édition des fichiers `.gitignore` | Optionnel |

> [!TIP]
> Les diagrammes Mermaid s'affichent nativement sur GitHub. Le plugin Mermaid ne sert qu'à les prévisualiser en local.

### 🎨 Style de code

Ajoutez un fichier `.editorconfig` à la racine pour que tous les contributeurs partagent le même formatage. Android Studio le lit automatiquement.

```ini
root = true

[*]
charset = utf-8
end_of_line = lf
insert_final_newline = true
trim_trailing_whitespace = true
indent_style = space
indent_size = 4

[*.{kt,kts}]
max_line_length = 120
ij_kotlin_imports_layout = *
ij_kotlin_allow_trailing_comma = true
ij_kotlin_allow_trailing_comma_on_call_site = true

[*.{xml,yml,yaml,json}]
indent_size = 2

[*.md]
trim_trailing_whitespace = false
```

**Réglages d'édition utiles**

- ✨ **Optimize imports on the fly** : *Settings → Editor → General → Auto Import*.
- 🧹 **Reformat on save** : *Settings → Tools → Actions on Save*, avec *Reformat code* et *Optimize imports*.
- 🔡 **Kotlin Code Style** : *Settings → Editor → Code Style → Kotlin → Set from… → Kotlin style guide*.
- 🔍 **Inspections Lint** : *Analyze → Inspect Code* avant une Pull Request, pour limiter les échecs du workflow `lint-check`.

### 📱 Appareils de test

**Émulateur recommandé**

| Paramètre | Valeur |
|---|---|
| Profil | Pixel (au choix) |
| Image système | **API 34**, Google APIs |
| Image minimale de compatibilité | API 26 |

*Chemin* : **Device Manager → Create Device**.

**Appareil physique**

1. Activez les **Options pour les développeurs** en appuyant 7 fois sur *Numéro de build*.
2. Activez le **Débogage USB**.
3. Vérifiez la connexion avec `adb devices`.

> [!IMPORTANT]
> Pour tester un provisioning Device Owner, utilisez un émulateur ou un appareil **sans compte configuré**. Un appareil personnel ne convient pas.

### 🗃️ Fichiers IDE et Git

Ne versionnez pas les fichiers propres à votre machine. Vérifiez que le `.gitignore` contient au minimum :

```gitignore
# Android Studio / IntelliJ
.idea/
*.iml
local.properties

# Gradle
.gradle/
build/
captures/

# Divers
.DS_Store
```

> [!CAUTION]
> `local.properties` contient le chemin local du SDK et peut contenir des secrets. Ne le commitez jamais.

Si vous souhaitez partager des réglages d'équipe, versionnez uniquement des fichiers ciblés, par exemple `.idea/codeStyles/` et `.idea/inspectionProfiles/`, plutôt que tout le dossier `.idea/`.
