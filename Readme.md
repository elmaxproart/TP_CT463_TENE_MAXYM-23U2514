# TP_0_ICT301_TENE_MAXYM

**Nom :** TENE BANA  
**Prénom :** MAXYM STEPHANE  
**Matricule :** 23U2524  
**UE :** ICT301  
**Filière :** ICT4D

## Principes SOLID

### 1. SRP (Single Responsibility Principle)
**Principe de responsabilité unique**  
Chaque classe doit avoir une seule raison de changer, c'est-à-dire qu'elle ne doit avoir qu'une seule responsabilité.

**Exemple :**  
- Avant : Une classe `Utilisateur` qui gère à la fois les informations de l'utilisateur et la sauvegarde en base de données.
- Après : Séparation en deux classes : `Utilisateur` (gestion des données) et `UtilisateurRepository` (gestion de la persistance).

### 2. OCP (Open/Closed Principle)
**Principe ouvert/fermé**  
Les entités logicielles doivent être ouvertes à l'extension mais fermées à la modification.

**Exemple :**  
- Avant : Une méthode qui utilise des conditions pour gérer différents types de formes.
- Après : Utilisation de l'héritage et du polymorphisme pour étendre le comportement sans modifier le code existant.

### 3. LSP (Liskov Substitution Principle)
**Principe de substitution de Liskov**  
Les objets d'un programme doivent pouvoir être remplacés par des instances de leurs sous-types sans altérer la correction du programme.

**Exemple :**  
- Avant : Une classe `Carré` qui hérite de `Rectangle` mais redéfinit les propriétés de manière incohérente.
- Après : Respect du contrat de la classe parente en s'assurant que les propriétés sont cohérentes.

### 4. ISP (Interface Segregation Principle)
**Principe de ségrégation des interfaces**  
Il est préférable d'avoir plusieurs interfaces spécifiques qu'une seule interface générique.

**Exemple :**  
- Avant : Une interface `Travailleur` avec des méthodes pour tous les types de travailleurs.
- Après : Plusieurs interfaces spécifiques (`Travailleur`, `Dormeur`, `Mangeur`) que les classes implémentent selon leurs besoins.

### 5. DIP (Dependency Inversion Principle)
**Principe d'inversion des dépendances**  
Les modules de haut niveau ne doivent pas dépendre des modules de bas niveau. Les deux doivent dépendre d'abstractions.

**Exemple :**  
- Avant : Une classe `Application` qui dépend directement d'une implémentation concrète de `BaseDeDonnées`.
- Après : `Application` dépend d'une interface `IBaseDeDonnées`, permettant de changer facilement l'implémentation.

## Structure du projet
```
TP_0_ICT301_TENE_MAXYM/
│   README.md
│   fichier.pdf
├───DIP/          # Exemples du principe DIP
├───ISP/          # Exemples du principe ISP
├───LSP/          # Exemples du principe LSP
├───OCP/          # Exemples du principe OCP
└───SRP/          # Exemples du principe SRP
```

## Comment exécuter les exemples
Chaque dossier contient des exemples de code illustrant les principes SOLID avant et après refactoring. Les fichiers sont organisés comme suit :
- `avant/` : Contient le code avant l'application du principe
- `apres/` : Contient le code après l'application du principe

## Auteur
- **Nom :** TENE
- **Prénom :** MAXYM
- **Date :** Décembre 2025