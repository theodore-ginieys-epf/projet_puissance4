
package sp4.console;

import sp4.modele.*;

public class MainConsole {

    public static void afficherPlateau(PlateauDeJeu plateau) {

        for (int l = 5; l >= 0; l--) {
            System.out.print((l + 1) + " | ");

            for (int c = 0; c < 7; c++) {
                CelluleDeGrille cellule = plateau.getCellule(l, c);

                String symbole = ".";

                if (cellule.estOccupee()) {
                    if ("rouge".equals(cellule.getJeton().getCouleur())) {
                        symbole = "R";
                    } else {
                        symbole = "J";
                    }
                }

                System.out.print(symbole + "   ");
            }

            System.out.println();
        }

        System.out.println("    1   2   3   4   5   6   7");
    }
}
