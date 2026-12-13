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
} else if (jeton == null && plateau.getCellule(l, c).aDesintegrateur()) {
    System.out.print("D ");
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

    afficherPlateau(partie.getPlateau());

    while (partie.getEtat().equals("en cours")) {

        System.out.println("Au tour de : "
                + partie.getJoueurCourant().getNom());

        System.out.println("1 - Poser un jeton");
        System.out.println("2 - Recuperer un jeton");

        if (partie.getJoueurCourant().getNombreDesintegrateurs() > 0) {
            System.out.println("3 - Desintegrer un jeton");
        }

        System.out.print("Votre choix : ");
        String choix = sc.nextLine();

        try {

            if (choix.equals("1")) {

                System.out.print("Colonne (1 a 7) : ");
                int colonne = Integer.parseInt(sc.nextLine()) - 1;

                if (colonne >= 0 && colonne < 7) {

                    int ligne = partie.getPlateau()
                            .trouverLigneDisponible(colonne);

                    boolean trouNoir = false;

                    if (ligne != -1) {
                        trouNoir = partie.getPlateau()
                                .getCellule(ligne, colonne).aTrouNoir();
                    }

                    if (!partie.poserJeton(colonne)) {
                        System.out.println("Coup refuse.");
                    } else if (trouNoir) {
                        System.out.println("Jeton absorbe par un trou noir !");
                    }

                } else {
                    System.out.println("Colonne invalide.");
                }

            } else if (choix.equals("2")) {

                System.out.print("Ligne (1 a 6) : ");
                int ligne = Integer.parseInt(sc.nextLine()) - 1;

                System.out.print("Colonne (1 a 7) : ");
                int colonne = Integer.parseInt(sc.nextLine()) - 1;

                if (!partie.recupererJeton(ligne, colonne)) {
                    System.out.println("Recuperation refusee.");
                }

            } else if (choix.equals("3")
                    && partie.getJoueurCourant().getNombreDesintegrateurs() > 0) {

                System.out.print("Ligne (1 a 6) : ");
                int ligne = Integer.parseInt(sc.nextLine()) - 1;

                System.out.print("Colonne (1 a 7) : ");
                int colonne = Integer.parseInt(sc.nextLine()) - 1;

                if (!partie.desintegrerJeton(ligne, colonne)) {
                    System.out.println("Desintegration refusee.");
                }

            } else {
                System.out.println("Choix invalide.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Saisie invalide.");
        }

        afficherPlateau(partie.getPlateau());

        System.out.println("Reserve rouge : "
                + partie.getJoueur("rouge").getNombreJetons());

        System.out.println("Desintegrateurs rouge : "
                + partie.getJoueur("rouge").getNombreDesintegrateurs());

        System.out.println("Reserve jaune : "
                + partie.getJoueur("jaune").getNombreJetons());

        System.out.println("Desintegrateurs jaune : "
                + partie.getJoueur("jaune").getNombreDesintegrateurs());
    }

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
  