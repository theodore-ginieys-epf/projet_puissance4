package sp4.modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Partie {
    private final Joueur[] joueurs = new Joueur[2];
    private final PlateauDeJeu plateau;
    private Joueur joueurCourant;
    private Joueur gagnant;
    private String etat;

    public Partie(String nomRouge, String nomJaune, Random hasard) {
        if (hasard == null) hasard = new Random();
        joueurs[0] = new Joueur(nomRouge, "rouge");
        joueurs[1] = new Joueur(nomJaune, "jaune");
        plateau = new PlateauDeJeu();
        joueurCourant = hasard.nextBoolean() ? joueurs[0] : joueurs[1];
        gagnant = null;
        etat = "en cours";
        placerEffets(hasard);
    }

    public PlateauDeJeu getPlateau() { return plateau; }
    public Joueur getJoueurCourant() { return joueurCourant; }

    public Joueur getJoueur(String couleur) {
        for (Joueur j : joueurs) if (j.getCouleur().equals(couleur)) return j;
        return null;
    }

    public String getEtat() { return etat; }
    public Joueur getGagnant() { return gagnant; }

    public boolean poserJeton(int colonne) {
        if (!"en cours".equals(etat) || colonne < 0 || colonne >= PlateauDeJeu.NB_COLONNES
                || joueurCourant.getNombreJetons() <= 0) return false;
        int ligne = plateau.trouverLigneDisponible(colonne);
        if (ligne < 0) return false;

        Jeton jeton = joueurCourant.retirerJetonReserve();
        CelluleDeGrille cellule = plateau.getCellule(ligne, colonne);
        if (cellule.aDesintegrateur()) {
            cellule.retirerDesintegrateur();
            joueurCourant.gagnerDesintegrateur();
        }
        if (cellule.aTrouNoir()) {
            cellule.retirerTrouNoir();
            // Le jeton est absorbé. Le bonus éventuel a déjà été collecté.
        } else {
            cellule.placerJeton(jeton);
        }
        terminerTour();
        return true;
    }

    public boolean recupererJeton(int ligne, int colonne) {
        if (!"en cours".equals(etat) || !plateau.estDansPlateau(ligne, colonne)) return false;
        CelluleDeGrille cible = plateau.getCellule(ligne, colonne);
        if (!cible.estOccupee()
                || !joueurCourant.getCouleur().equals(cible.getJeton().getCouleur())) return false;
        Jeton retire = plateau.retirerJetonEtTasser(ligne, colonne);
        joueurCourant.remettreEnReserve(retire);
        terminerTour();
        return true;
    }

    public boolean desintegrerJeton(int ligne, int colonne) {
        if (!"en cours".equals(etat) || !plateau.estDansPlateau(ligne, colonne)
                || joueurCourant.getNombreDesintegrateurs() <= 0) return false;
        CelluleDeGrille cible = plateau.getCellule(ligne, colonne);
        if (!cible.estOccupee()
                || joueurCourant.getCouleur().equals(cible.getJeton().getCouleur())) return false;
        joueurCourant.depenserDesintegrateur();
        plateau.retirerJetonEtTasser(ligne, colonne);
        terminerTour();
        return true;
    }

    private void terminerTour() {
        boolean rouge = plateau.aAlignement("rouge");
        boolean jaune = plateau.aAlignement("jaune");
        if (rouge && jaune) {
            gagnant = joueurCourant == joueurs[0] ? joueurs[1] : joueurs[0];
            etat = "victoire";
            return;
        }
        if (rouge || jaune) {
            gagnant = rouge ? joueurs[0] : joueurs[1];
            etat = "victoire";
            return;
        }
        joueurCourant = joueurCourant == joueurs[0] ? joueurs[1] : joueurs[0];
        if (!peutJouer(joueurCourant)) etat = "nulle";
    }

    private boolean peutJouer(Joueur joueur) {
        if (joueur.getNombreJetons() > 0) {
            for (int c = 0; c < PlateauDeJeu.NB_COLONNES; c++) {
                if (plateau.trouverLigneDisponible(c) >= 0) return true;
            }
        }
        for (int l = 0; l < PlateauDeJeu.NB_LIGNES; l++) {
            for (int c = 0; c < PlateauDeJeu.NB_COLONNES; c++) {
                CelluleDeGrille cellule = plateau.getCellule(l, c);
                if (cellule.estOccupee()) {
                    String couleur = cellule.getJeton().getCouleur();
                    if (joueur.getCouleur().equals(couleur)) return true;
                    if (joueur.getNombreDesintegrateurs() > 0) return true;
                }
            }
        }
        return false;
    }

    private void placerEffets(Random hasard) {
        ArrayList<Integer> positions = new ArrayList<>();
        for (int i = 0; i < PlateauDeJeu.NB_LIGNES * PlateauDeJeu.NB_COLONNES; i++) positions.add(i);
        Collections.shuffle(positions, hasard);
        ArrayList<Integer> trous = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            int pos = positions.get(i);
            int l = pos / PlateauDeJeu.NB_COLONNES;
            int c = pos % PlateauDeJeu.NB_COLONNES;
            plateau.getCellule(l, c).placerTrouNoir();
            trous.add(pos);
        }
        Collections.shuffle(trous, hasard);
        for (int i = 0; i < 2; i++) {
            int pos = trous.get(i);
            plateau.getCellule(pos / 7, pos % 7).placerDesintegrateur();
        }
        int bonusVisibles = 0;
        for (int i = 5; i < positions.size() && bonusVisibles < 3; i++) {
            int pos = positions.get(i);
            plateau.getCellule(pos / 7, pos % 7).placerDesintegrateur();
            bonusVisibles++;
        }
    }
}
