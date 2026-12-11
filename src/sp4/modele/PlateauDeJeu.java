
package sp4.modele;

public class PlateauDeJeu {
    public static final int NB_LIGNES = 6;
    public static final int NB_COLONNES = 7;

    private CelluleDeGrille[][] cellules;

    public PlateauDeJeu() {
        cellules = new CelluleDeGrille[NB_LIGNES][NB_COLONNES];

        for (int l = 0; l < NB_LIGNES; l++) {
            for (int c = 0; c < NB_COLONNES; c++) {
                cellules[l][c] = new CelluleDeGrille();
            }
        }
    }

    public boolean estDansPlateau(int ligne, int colonne) {
        return ligne >= 0 && ligne < NB_LIGNES
                && colonne >= 0 && colonne < NB_COLONNES;
    }

    public CelluleDeGrille getCellule(int ligne, int colonne) {
        if (!estDansPlateau(ligne, colonne)) {
            return null;
        }
        return cellules[ligne][colonne];
    }

    public int trouverLigneDisponible(int colonne) {
        if (colonne < 0 || colonne >= NB_COLONNES) {
            return -1;
        }

        for (int l = 0; l < NB_LIGNES; l++) {
            if (!cellules[l][colonne].estOccupee()) {
                return l;
            }
        }

        return -1;
    }
}
