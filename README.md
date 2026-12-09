# Super Puissance 4 — EPF CPO

Projet Java NetBeans (Ant) conforme aux six jalons du sujet.

## Ouvrir dans NetBeans
1. Décompresser l'archive.
2. Dans NetBeans : **File > Open Project** puis choisir le dossier `SuperPuissance4_NetBeans`.
3. Lancer `sp4.ihm.MainGraphique` pour l'interface graphique.
4. Lancer `sp4.console.MainConsole` pour la version console.

## Organisation
- `sp4.modele` : règles et objets du jeu.
- `sp4.console` : version clavier.
- `sp4.ihm` : interface Swing.
- `images` : cinq icônes PNG utilisées par l'interface.

Les actions de jeu sont toutes arbitrées par `Partie`, commune aux deux interfaces.

## Remarque
La fenêtre Swing est construite directement dans `FenetreJeu.java` (sans fichier `.form` généré).
Cela permet d'ouvrir et d'exécuter le projet sans dépendre du concepteur visuel NetBeans.

## Groupe
- Théodore Ginieys
- Augustin Marache
- Hippolyte Langeron

Dépôt GitHub de départ : https://github.com/theodore-ginieys-epf/testgit_projet_puissance4
