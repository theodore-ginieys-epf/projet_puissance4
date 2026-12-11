package sp4.console;

import java.util.Scanner;
import java.util.Random;
import sp4.modele.*;

public class MainConsole {

    public static void afficherPlateau(PlateauDeJeu plateau) {

        for (int l = 5; l >= 0; l--) {
            System.out.print((l + 1) + "  ");

            for (int c = 0; c < 7; c++) {

                Jeton jeton = plateau.getCellule(l, c).getJeton();

               if (plateau.getCellule(l, c).aTrouNoir()) {
    System.out.print("@ ");
} else if (jeton == null) {
    System.out.print(". ");
} else if (jeton.getCouleur().equals("rouge")) {
                    System.out.print("R ");
                } else {
                    System.out.print("J ");
                }
            }

            System.out.println();
        }

        System.out.println("   1 2 3 4 5 6 7");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nom du joueur rouge : ");
        String rouge = sc.nextLine();

        System.out.print("Nom du joueur jaune : ");
        String jaune = sc.nextLine();

        Partie partie = new Partie(rouge, jaune, new Random());

        while (partie.getEtat().equals("en cours")) {

            afficherPlateau(partie.getPlateau());

            System.out.println("Au tour de : "
                    + partie.getJoueurCourant().getNom());

            System.out.print("Choisissez une colonne (1 a 7) : ");

            String saisie = sc.nextLine();

            try {
                int colonne = Integer.parseInt(saisie);

                if (colonne < 1 || colonne > 7) {
                    System.out.println("Colonne invalide.");
                } 
                else {
    int ligne = partie.getPlateau()
            .trouverLigneDisponible(colonne - 1);

    boolean trouNoir = false;

    if (ligne != -1) {
        trouNoir = partie.getPlateau()
                .getCellule(ligne, colonne - 1).aTrouNoir();
    }

    if (!partie.poserJeton(colonne - 1)) {
        System.out.println("Coup refuse.");
    } else if (trouNoir) {
        System.out.println("Jeton absorbe par un trou noir !");
    }
}

            } catch (NumberFormatException e) {
                System.out.println("Saisie invalide.");
            }

            System.out.println("Joueur courant : "
                    + partie.getJoueurCourant().getCouleur());

            System.out.println("Reserve rouge : "
                    + partie.getJoueur("rouge").getNombreJetons());

            System.out.println("Reserve jaune : "
                    + partie.getJoueur("jaune").getNombreJetons());
        }

        afficherPlateau(partie.getPlateau());

        if (partie.getEtat().equals("victoire")) {
            System.out.println("Gagnant : "
                    + partie.getGagnant().getNom());

            System.out.println("Couleur : "
                    + partie.getGagnant().getCouleur());
        } else {
            System.out.println("Match nul.");
        }

        sc.close();
        
     
    }
}