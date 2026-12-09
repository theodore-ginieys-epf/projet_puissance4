package sp4.modele;

public class PlateauDeJeu {
    public static final int NB_LIGNES = 6;
    public static final int NB_COLONNES = 7;
    private final CelluleDeGrille[][] cellules;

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
        if (!estDansPlateau(ligne, colonne)) return null;
        return cellules[ligne][colonne];
    }

    public int trouverLigneDisponible(int colonne) {
        if (colonne < 0 || colonne >= NB_COLONNES) return -1;
        for (int l = 0; l < NB_LIGNES; l++) {
            if (!cellules[l][colonne].estOccupee()) return l;
        }
        return -1;
    }

    public boolean aAlignement(String couleur) {
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
        for (int l = 0; l < NB_LIGNES; l++) {
            for (int c = 0; c < NB_COLONNES; c++) {
                Jeton depart = cellules[l][c].getJeton();
                if (depart == null || !couleur.equals(depart.getCouleur())) continue;
                for (int[] d : directions) {
                    int compte = 1;
                    int nl = l + d[0], nc = c + d[1];
                    while (estDansPlateau(nl, nc)) {
                        Jeton suivant = cellules[nl][nc].getJeton();
                        if (suivant == null || !couleur.equals(suivant.getCouleur())) break;
                        compte++;
                        if (compte >= 4) return true;
                        nl += d[0];
                        nc += d[1];
                    }
                }
            }
        }
        return false;
    }

    Jeton retirerJetonEtTasser(int ligne, int colonne) {
        if (!estDansPlateau(ligne, colonne) || !cellules[ligne][colonne].estOccupee()) return null;
        Jeton retire = cellules[ligne][colonne].retirerJeton();
        for (int l = ligne; l < NB_LIGNES - 1; l++) {
            CelluleDeGrille dessous = cellules[l][colonne];
            CelluleDeGrille dessus = cellules[l + 1][colonne];
            if (dessus.estOccupee()) dessous.placerJeton(dessus.retirerJeton());
        }
        cellules[NB_LIGNES - 1][colonne].retirerJeton();
        return retire;
    }
}
