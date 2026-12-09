package sp4.console;

import java.util.Random;
import java.util.Scanner;
import sp4.modele.*;

public class MainConsole {
    public static void afficherPlateau(PlateauDeJeu plateau) {
        for (int l = 5; l >= 0; l--) {
            System.out.print((l + 1) + " | ");
            for (int c = 0; c < 7; c++) {
                CelluleDeGrille cellule = plateau.getCellule(l, c);
                String symbole = ".";
                if (cellule.estOccupee()) {
                    symbole = "rouge".equals(cellule.getJeton().getCouleur()) ? "R" : "J";
                } else if (cellule.aTrouNoir()) symbole = "@";
                else if (cellule.aDesintegrateur()) symbole = "D";
                System.out.print(symbole + "   ");
            }
            System.out.println();
        }
        System.out.println("    1   2   3   4   5   6   7");
    }

    private static int lireEntier(Scanner sc, String invite) {
        while (true) {
            System.out.print(invite);
            String ligne = sc.nextLine();
            try { return Integer.parseInt(ligne.trim()); }
            catch (NumberFormatException e) { System.out.println("Saisie invalide."); }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du joueur rouge : ");
        String rouge = sc.nextLine().trim();
        System.out.print("Nom du joueur jaune : ");
        String jaune = sc.nextLine().trim();
        if (rouge.isEmpty()) rouge = "Joueur rouge";
        if (jaune.isEmpty()) jaune = "Joueur jaune";
        Partie partie = new Partie(rouge, jaune, new Random());

        while ("en cours".equals(partie.getEtat())) {
            afficherPlateau(partie.getPlateau());
            Joueur courant = partie.getJoueurCourant();
            System.out.println("\nAu tour de " + courant.getNom() + " (" + courant.getCouleur() + ")");
            System.out.println("Réserve : " + courant.getNombreJetons()
                    + " | Désintégrateurs : " + courant.getNombreDesintegrateurs());
            System.out.println("1. Poser  2. Récupérer"
                    + (courant.getNombreDesintegrateurs() > 0 ? "  3. Désintégrer" : ""));
            int choix = lireEntier(sc, "Votre action : ");
            boolean ok = false;
            if (choix == 1) {
                int col = lireEntier(sc, "Colonne (1 à 7) : ");
                ok = partie.poserJeton(col - 1);
            } else if (choix == 2 || choix == 3) {
                int ligne = lireEntier(sc, "Ligne (1 à 6) : ");
                int col = lireEntier(sc, "Colonne (1 à 7) : ");
                ok = choix == 2 ? partie.recupererJeton(ligne - 1, col - 1)
                                : partie.desintegrerJeton(ligne - 1, col - 1);
            }
            if (!ok) System.out.println("Action refusée : vérifiez votre choix.");
        }
        afficherPlateau(partie.getPlateau());
        if ("victoire".equals(partie.getEtat()))
            System.out.println("Victoire de " + partie.getGagnant().getNom() + " !");
        else System.out.println("Match nul.");
    }
}
