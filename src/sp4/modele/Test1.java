
package sp4.modele;

import sp4.console.MainConsole;

public class Test1 {

    public static void main(String[] args) {

        Joueur alice = new Joueur("Alice", "rouge");

        System.out.println("Nom : " + alice.getNom());
        System.out.println("Couleur : " + alice.getCouleur());
        System.out.println("Jetons au départ : " + alice.getNombreJetons());

        alice.retirerJetonReserve();

        System.out.println("Jetons après retrait : " + alice.getNombreJetons());

        PlateauDeJeu plateau = new PlateauDeJeu();
        System.out.println("Première ligne disponible : "
        + plateau.trouverLigneDisponible(0));

        System.out.println("\nTest des limites :");
        System.out.println(plateau.estDansPlateau(0, 0));
        System.out.println(plateau.estDansPlateau(5, 6));
        System.out.println(plateau.estDansPlateau(6, 0));
        System.out.println(plateau.estDansPlateau(0, 7));

        System.out.println("\nPlateau vide :");
        MainConsole.afficherPlateau(plateau);

        plateau.getCellule(0, 0).placerJeton(new Jeton("rouge"));
        plateau.getCellule(1, 0).placerJeton(new Jeton("jaune"));

        System.out.println("\nAprès placement :");
        MainConsole.afficherPlateau(plateau);

        System.out.println("Ligne disponible colonne 1 : "
                + plateau.trouverLigneDisponible(0));
        
        // Remplir le reste de la première colonne
        for (int i = 0; i < 4; i++) {
            int ligne = plateau.trouverLigneDisponible(0);
            plateau.getCellule(ligne, 0).placerJeton(new Jeton("rouge"));
        }

        System.out.println("\nColonne complète :");
        MainConsole.afficherPlateau(plateau);

        System.out.println("Ligne disponible colonne 1 : "
                + plateau.trouverLigneDisponible(0));

        System.out.println("Ligne disponible colonne 2 : "
                + plateau.trouverLigneDisponible(1));
                
       System.out.println("\nTest de la diagonale");

PlateauDeJeu plateau2 = new PlateauDeJeu();

plateau2.getCellule(0, 0).placerJeton(new Jeton("rouge"));
plateau2.getCellule(1, 1).placerJeton(new Jeton("rouge"));
plateau2.getCellule(2, 2).placerJeton(new Jeton("rouge"));

System.out.println(plateau2.aAlignement("rouge"));

plateau2.getCellule(3, 3).placerJeton(new Jeton("rouge"));

System.out.println(plateau2.aAlignement("rouge"));
System.out.println(plateau2.aAlignement("jaune"));

System.out.println("\nTest apres une victoire");

Partie partie = new Partie("Alice", "Bob", new java.util.Random(0));

for (int l = 0; l < 6; l++) {
    for (int c = 0; c < 7; c++) {
        partie.getPlateau().getCellule(l, c).retirerTrouNoir();
    }
}
partie.poserJeton(0);
partie.poserJeton(1);
partie.poserJeton(0);
partie.poserJeton(1);
partie.poserJeton(0);
partie.poserJeton(1);
partie.poserJeton(0);

System.out.println(partie.getEtat());
System.out.println(partie.getGagnant().getCouleur());
System.out.println(partie.poserJeton(2));

System.out.println("\nTest du match nul");

Partie partieNulle = new Partie("Alice", "Bob", new java.util.Random(0));

for (int l = 0; l < 6; l++) {
    for (int c = 0; c < 7; c++) {
        partieNulle.getPlateau().getCellule(l, c).retirerTrouNoir();
    }
}
String[] grille = {
    "RRJJRRJ",
    "JJRRJJR",
    "RRJJRRJ",
    "JJRRJJR",
    "RRJJRRJ",
    "JJRRJJ."
};

for (int l = 0; l < 6; l++) {
    for (int c = 0; c < 7; c++) {

        if (grille[l].charAt(c) == 'R') {
            partieNulle.getPlateau().getCellule(l, c)
                    .placerJeton(new Jeton("rouge"));
        }

        if (grille[l].charAt(c) == 'J') {
            partieNulle.getPlateau().getCellule(l, c)
                    .placerJeton(new Jeton("jaune"));
        }
    }
}

partieNulle.poserJeton(6);

MainConsole.afficherPlateau(partieNulle.getPlateau());

System.out.println(partieNulle.getEtat());
System.out.println(partieNulle.getGagnant());

System.out.println("\nTest de cinq jetons alignes");

PlateauDeJeu plateau3 = new PlateauDeJeu();

for (int c = 0; c < 5; c++) {
    plateau3.getCellule(0, c).placerJeton(new Jeton("rouge"));
}

System.out.println(plateau3.aAlignement("rouge"));

System.out.println("\nTest diagonale descendante");

PlateauDeJeu plateau4 = new PlateauDeJeu();

for (int i = 0; i < 4; i++) {
    plateau4.getCellule(i, 6 - i).placerJeton(new Jeton("rouge"));
}

System.out.println(plateau4.aAlignement("rouge"));

System.out.println("\nTest du nombre de trous noirs");

for (int graine = 0; graine < 2; graine++) {

    Partie partieTrous = new Partie("Alice", "Bob",
            new java.util.Random(graine));

    int compteur = 0;

    for (int l = 0; l < 6; l++) {
        for (int c = 0; c < 7; c++) {
            if (partieTrous.getPlateau().getCellule(l, c).aTrouNoir()) {
                compteur++;
            }
        }
    }

    System.out.println("Trous noirs : " + compteur);
}
System.out.println("\nTest absorption trou noir");

Partie partieAbsorption = new Partie("Alice", "Bob",
        new java.util.Random(0));

for (int l = 0; l < 6; l++) {
    for (int c = 0; c < 7; c++) {
        partieAbsorption.getPlateau().getCellule(l, c)
                .retirerTrouNoir();
    }
}

partieAbsorption.getPlateau().getCellule(1, 0)
        .placerTrouNoir();

for (int i = 0; i < 3; i++) {
    System.out.println(partieAbsorption.poserJeton(0));

    MainConsole.afficherPlateau(partieAbsorption.getPlateau());

    System.out.println("Reserve rouge : "
            + partieAbsorption.getJoueur("rouge").getNombreJetons());

    System.out.println("Reserve jaune : "
            + partieAbsorption.getJoueur("jaune").getNombreJetons());
}
System.out.println("=== TESTS JALON 4 ===");

for (int essai = 0; essai < 2; essai++) {

    Partie partieJ4 = new Partie("Alice", "Bob",
            new java.util.Random(0));

    PlateauDeJeu plateauJ4 = partieJ4.getPlateau();

    for (int l = 0; l < 6; l++) {
        for (int c = 0; c < 7; c++) {
            plateauJ4.getCellule(l, c).retirerTrouNoir();
        }
    }

    String[] grilleJ4 = {
        "JJJR...",
        "RRRJ...",
        "...R...",
        ".......",
        ".......",
        "......."
    };

    for (int l = 0; l < 6; l++) {
        for (int c = 0; c < 7; c++) {

            if (grilleJ4[l].charAt(c) == 'R') {
                plateauJ4.getCellule(l, c).placerJeton(
                    partieJ4.getJoueur("rouge").retirerJetonReserve());
            }

            if (grilleJ4[l].charAt(c) == 'J') {
                plateauJ4.getCellule(l, c).placerJeton(
                    partieJ4.getJoueur("jaune").retirerJetonReserve());
            }
        }
    }

    if (essai == 0) {

        System.out.println("Test recuperation et tassement");

        sp4.console.MainConsole.afficherPlateau(plateauJ4);

        System.out.println(partieJ4.recupererJeton(0, 3));

        sp4.console.MainConsole.afficherPlateau(plateauJ4);

        System.out.println(partieJ4.getEtat());
        System.out.println(partieJ4.getGagnant().getCouleur());
        System.out.println(partieJ4.getJoueur("rouge").getNombreJetons());

    } else {

        System.out.println("Test recuperation adverse");

        System.out.println(partieJ4.recupererJeton(0, 0));
        System.out.println(partieJ4.getJoueurCourant().getCouleur());
        System.out.println(partieJ4.getJoueur("rouge").getNombreJetons());
        System.out.println(plateauJ4.getCellule(0, 0).getJeton().getCouleur());
    }
}
    
System.out.println("TEST J5 - Les bonus caches");

Partie partieJ5 = new Partie("Alice", "Bob", new java.util.Random(0));

int nbTrous = 0;
int nbBonus = 0;
int nbSuperpositions = 0;
int nbVisibles = 0;

for (int l = 0; l < 6; l++) {
    for (int c = 0; c < 7; c++) {

        CelluleDeGrille cellule = partieJ5.getPlateau().getCellule(l, c);

        if (cellule.aTrouNoir()) {
            nbTrous++;
        }

        if (cellule.aDesintegrateur()) {
            nbBonus++;

            if (cellule.aTrouNoir()) {
                nbSuperpositions++;
            } else {
                nbVisibles++;
            }
        }
    }
System.out.println("Trous noirs : " + nbTrous);
System.out.println("Bonus : " + nbBonus);
System.out.println("Superpositions : " + nbSuperpositions);
System.out.println("D visibles : " + nbVisibles);

System.out.println("TEST J5 - Collecter, refuser, puis desintegrer");

Partie partieJ5bis = new Partie("Alice", "Bob", new java.util.Random(0));



partieJ5bis.getPlateau().getCellule(0, 0).placerTrouNoir();
partieJ5bis.getPlateau().getCellule(0, 0).placerDesintegrateur();

partieJ5bis.poserJeton(0);

System.out.println("Cellule vide : "
        + !partieJ5bis.getPlateau().getCellule(0, 0).estOccupee());

System.out.println("Stock rouge : "
        + partieJ5bis.getJoueur("rouge").getNombreDesintegrateurs());

partieJ5bis.poserJeton(1);

System.out.println(partieJ5bis.desintegrerJeton(0, 0));
System.out.println(partieJ5bis.desintegrerJeton(0, 1));

System.out.println("Stock rouge : "
        + partieJ5bis.getJoueur("rouge").getNombreDesintegrateurs());

System.out.println("Reserve jaune : "
        + partieJ5bis.getJoueur("jaune").getNombreJetons());

System.out.println("Jeton jaune disparu : "
        + !partieJ5bis.getPlateau().getCellule(0, 1).estOccupee());

System.out.println("Joueur courant : "
        + partieJ5bis.getJoueurCourant().getCouleur());
}
}
}
    
