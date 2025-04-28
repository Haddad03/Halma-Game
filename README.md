# TP4 - INF2050 - Hiver 2025

**Nom :** Elias Al Haddad, Anis Yaya, Madeleine Mendy
**Code permanent :** ALHE74110304, YAYA92080300, MENM92350100

---

## Sujet

Développement d'une application console pour le jeu **Halma** avec :
- Un contrôleur (`ControllerImpl`)
- Un modèle (`ModelImpl`, `BoardImpl`)
- Deux intelligences artificielles (`KeksliMoveSelector`, `MadMaxMoveSelector`)
- Une fabrique de modèle (`StarModelFactory`)
- Des tests unitaires et d'intégration
- Intégration continue avec GitLab CI

---

## Instructions pour exécuter

### 1. Prérequis

- Java JDK 17 ou plus
- Maven 3.6+
- Git

---

### 2. Compilation et tests

Dans le dossier du projet :

```bash
mvn clean verify 
```

Cela :
- Compile le projet
- Lance tous les tests (unitaires et intégration)
- Génère le rapport de couverture Jacoco (`target/site/jacoco/index.html`)
- Génère la documentation Javadoc (`target/site/apidocs/index.html`)

---

### 3. Exécution du jeu

**Version MadMax (par défaut)** :
```bash
mvn exec:java -Dexec.args="1 AI Quentin Hafedh"
```

**Version Keksli** :
```bash
mvn exec:java -Pkeksli -Dexec.args="1 AI Quentin Hafedh"
```

---

### 4. Génération du JAR

Pour construire le fichier JAR exécutable :

```bash
mvn clean package
```

Le fichier sera généré dans :

```bash
target/halma.jar
```

Exécution :

```bash
java -jar target/halma.jar 1 AI Quentin Hafedh
```

---

### 5. Visualiser la documentation

- Rapport de couverture : `target/site/jacoco/index.html`
- Documentation Javadoc : `target/site/apidocs/index.html`

---

## Particularités

- La logique du contrôleur respecte toutes les contraintes de validation imposées par les tests de l'interface `AbstractStarControllerTest`.
- La détection de fin de partie (`isGameOver`) gère aussi bien les victoires que les blocages.
- Les IA respectent les exigences de tri ou de sélection aléatoire.
- Le projet respecte la couverture de tests > 90%.
- La configuration GitLab CI permet la génération de Pages avec la documentation et le binaire.

---