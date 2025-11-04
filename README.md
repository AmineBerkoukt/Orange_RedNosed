# Red Nosed Reports - Analyseur de Rapports de Sécurité
## BERKOUKT Amine - amine.berkoukt@gmail.com
J’ai utilisé Java pour résoudre ce problème, puisque c’est un langage que je maîtrise et dans lequel je suis certifié par Oracle.


## Critères de Sélection
Un rapport est **safe** si :
- Tous les niveaux sont **croissants** OU **décroissants** (pas de changement de direction)
- Deux niveaux adjacents diffèrent de **1 à 3** (inclus)

## Fonctionnement

### 1. **Gestion des Ressources**
- `openFile()` : ouvre le fichier en lecture sécurisée
- `closeFile()` : ferme le fichier pour éviter les fuites mémoire

### 2. **Analyse Principale** (`analyzeReports`)
- Lecture ligne par ligne du fichier et suppression des éspaces
- Transformation des chaînes en tableaux d'entiers
- Validation de chaque rapport via `isSafe()`
- Comptage des rapports valides

### 3. **Validation** (`isSafe`)
- Basé sur le critère de selection cité ci-dessus
- Déterminer la tendance (croissant/décroissant) sur les deux premiers niveaux
- Parcourt toutes les paires adjacentes
- Vérifie la cohérence de direction et la magnitude des différences