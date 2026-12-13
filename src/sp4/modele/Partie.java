package sp4.modele;

import java.util.Random;

public class Partie {

    private Joueur rouge;
    private Joueur jaune;
    private Joueur joueurCourant;
    private Joueur gagnant;
    private PlateauDeJeu plateau;
    private String etat;

    public Partie(String nomRouge, String nomJaune, Random hasard) {

        rouge = new Joueur(nomRouge, "rouge");
        jaune = new Joueur(nomJaune, "jaune");

        plateau = new PlateauDeJeu();
        etat = "en cours";
        gagnant = null;

        if (hasard.nextBoolean()) {
            joueurCourant = rouge;
        } else {
            joueurCourant = jaune;
        }
        placerEffets(hasard);
    }

    public PlateauDeJeu getPlateau() {
        return plateau;
    }

    public Joueur getJoueurCourant() {
        return joueurCourant;
    }

    public Joueur getJoueur(String couleur) {
        if ("rouge".equals(couleur)) {
            return rouge;
        }
        if ("jaune".equals(couleur)) {
            return jaune;
        }
        return null;
    }

    public String getEtat() {
        return etat;
    }

    public Joueur getGagnant() {
        return gagnant;
    }

    public boolean poserJeton(int colonne) {

    if (!etat.equals("en cours")) {
        return false;
    }

    if (colonne < 0 || colonne >= 7) {
        return false;
    }

    if (joueurCourant.getNombreJetons() == 0) {
        return false;
    }

    int ligne = plateau.trouverLigneDisponible(colonne);

    if (ligne == -1) {
        return false;
    }

    Jeton jeton = joueurCourant.retirerJetonReserve();

    CelluleDeGrille cellule = plateau.getCellule(ligne, colonne);

    if (cellule.aDesintegrateur()) {
        joueurCourant.gagnerDesintegrateur();
        cellule.retirerDesintegrateur();
    }

    if (cellule.aTrouNoir()) {
        cellule.retirerTrouNoir();
    } else {
        cellule.placerJeton(jeton);
    }

    terminerTour();
    return true;
}

    public boolean peutJouer(Joueur joueur) {

    if (joueur.getNombreJetons() > 0) {
        for (int c = 0; c < 7; c++) {
            if (plateau.trouverLigneDisponible(c) != -1) {
                return true;
            }
        }
    }

    for (int l = 0; l < 6; l++) {
        for (int c = 0; c < 7; c++) {

            Jeton jeton = plateau.getCellule(l, c).getJeton();

            if (jeton != null) {

                if (jeton.getCouleur().equals(joueur.getCouleur())) {
                    return true;
                }

                if (!jeton.getCouleur().equals(joueur.getCouleur())
                        && joueur.getNombreDesintegrateurs() > 0) {
                    return true;
                }
            }
        }
    }

    return false;
}
    private void terminerTour() {

        boolean victoireRouge = plateau.aAlignement("rouge");
        boolean victoireJaune = plateau.aAlignement("jaune");

        Joueur adversaire;

        if (joueurCourant == rouge) {
            adversaire = jaune;
        } else {
            adversaire = rouge;
        }

        if (victoireRouge && victoireJaune) {
            gagnant = adversaire;
        } else if (victoireRouge) {
            gagnant = rouge;
        } else if (victoireJaune) {
            gagnant = jaune;
        }

        if (gagnant != null) {
            etat = "victoire";
            return;
        }

        joueurCourant = adversaire;

        if (!peutJouer(joueurCourant)) {
            etat = "nulle";
        }
    }
    private void placerEffets(Random hasard) {

    int compteur = 0;

    while (compteur < 5) {
        int ligne = hasard.nextInt(6);
        int colonne = hasard.nextInt(7);

        if (!plateau.getCellule(ligne, colonne).aTrouNoir()) {
            plateau.getCellule(ligne, colonne).placerTrouNoir();
            compteur++;
        }
    }

    compteur = 0;

    while (compteur < 2) {
        int ligne = hasard.nextInt(6);
        int colonne = hasard.nextInt(7);

        CelluleDeGrille cellule = plateau.getCellule(ligne, colonne);

        if (cellule.aTrouNoir() && !cellule.aDesintegrateur()) {
            cellule.placerDesintegrateur();
            compteur++;
        }
    }

    compteur = 0;

    while (compteur < 3) {
        int ligne = hasard.nextInt(6);
        int colonne = hasard.nextInt(7);

        CelluleDeGrille cellule = plateau.getCellule(ligne, colonne);

        if (!cellule.aTrouNoir() && !cellule.aDesintegrateur()) {
            cellule.placerDesintegrateur();
            compteur++;
        }
    }
}
    public boolean desintegrerJeton(int ligne, int colonne) {

    if (!etat.equals("en cours")) {
        return false;
    }

    if (!plateau.estDansPlateau(ligne, colonne)) {
        return false;
    }

    if (joueurCourant.getNombreDesintegrateurs() == 0) {
        return false;
    }

    Jeton jeton = plateau.getCellule(ligne, colonne).getJeton();

    if (jeton == null) {
        return false;
    }

    if (jeton.getCouleur().equals(joueurCourant.getCouleur())) {
        return false;
    }

    joueurCourant.depenserDesintegrateur();

    plateau.retirerJetonEtTasser(ligne, colonne);

    terminerTour();

    return true;
}
    public boolean recupererJeton(int ligne, int colonne) {

    if (!etat.equals("en cours")) {
        return false;
    }

    if (!plateau.estDansPlateau(ligne, colonne)) {
        return false;
    }

    Jeton jeton = plateau.getCellule(ligne, colonne).getJeton();

    if (jeton == null) {
        return false;
    }

    if (!jeton.getCouleur().equals(joueurCourant.getCouleur())) {
        return false;
    }

    jeton = plateau.retirerJetonEtTasser(ligne, colonne);

    joueurCourant.remettreEnReserve(jeton);

    terminerTour();

    return true;
}
}