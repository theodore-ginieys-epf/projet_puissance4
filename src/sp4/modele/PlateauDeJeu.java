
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
    public boolean aAlignement(String couleur) {

    int[][] directions = {
        {0, 1}, {1, 0}, {1, 1}, {1, -1}
    };

    for (int l = 0; l < 6; l++) {
        for (int c = 0; c < 7; c++) {

            for (int[] direction : directions) {

                int compteur = 0;

                for (int k = 0; k < 4; k++) {

                    int ligne = l + k * direction[0];
                    int colonne = c + k * direction[1];

                    if (!estDansPlateau(ligne, colonne)) {
                        break;
                    }

                    Jeton jeton = getCellule(ligne, colonne).getJeton();

                    if (jeton == null
                            || !couleur.equals(jeton.getCouleur())) {
                        break;
                    }

                    compteur++;
                }

                if (compteur == 4) {
                    return true;
                }
            }
        }
    }

    return false;
}
    public Jeton retirerJetonEtTasser(int ligne, int colonne) {

    if (!estDansPlateau(ligne, colonne)) {
        return null;
    }

    if (!getCellule(ligne, colonne).estOccupee()) {
        return null;
    }

    Jeton jetonRetire = getCellule(ligne, colonne).retirerJeton();

    for (int l = ligne; l < 5; l++) {

        Jeton jetonDessus = getCellule(l + 1, colonne).retirerJeton();

        if (jetonDessus != null) {
            getCellule(l, colonne).placerJeton(jetonDessus);
        }
    }

    return jetonRetire;
}
}
