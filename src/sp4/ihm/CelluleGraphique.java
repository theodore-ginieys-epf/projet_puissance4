package sp4.ihm;

import javax.swing.JButton;
import javax.swing.ImageIcon;
import sp4.modele.CelluleDeGrille;

public class CelluleGraphique extends JButton {

    private final CelluleDeGrille cellule;
    private final int ligne, colonne;

    private static ImageIcon charger(String fichier) {
        java.net.URL url = CelluleGraphique.class.getResource(
                "/images/" + fichier);

        if (url == null) {
            throw new IllegalStateException("Image absente : " + fichier);
        }

        return new ImageIcon(url);
    }

    private static final ImageIcon VIDE = charger("celluleVide.png");
    private static final ImageIcon ROUGE = charger("jetonRouge.png");
    private static final ImageIcon JAUNE = charger("jetonJaune.png");
    private static final ImageIcon TROU = charger("trouNoir.png");
    private static final ImageIcon BONUS = charger("desintegrateur.png");

    public CelluleGraphique(CelluleDeGrille cellule, int ligne, int colonne) {
        this.cellule = cellule;
        this.ligne = ligne;
        this.colonne = colonne;

        setPreferredSize(new java.awt.Dimension(96, 96));
        setMargin(new java.awt.Insets(0, 0, 0, 0));
        setBorderPainted(false);
        setToolTipText("Ligne " + (ligne + 1) + ", colonne " + (colonne + 1));

        actualiserIcone();
    }

    public int getLigne() {
        return ligne;
    }

    public int getColonne() {
        return colonne;
    }

    public void actualiserIcone() {

        ImageIcon icone;

        if (cellule.estOccupee()) {
            if ("rouge".equals(cellule.getJeton().getCouleur())) {
                icone = ROUGE;
            } else {
                icone = JAUNE;
            }
        } else if (cellule.aTrouNoir()) {
            icone = TROU;
        } else if (cellule.aDesintegrateur()) {
            icone = BONUS;
        } else {
            icone = VIDE;
        }

        ImageIcon iconeRedimensionnee = new ImageIcon(
    icone.getImage().getScaledInstance(
        70, 70, java.awt.Image.SCALE_SMOOTH
    )
);

setIcon(iconeRedimensionnee);
setDisabledIcon(iconeRedimensionnee);
    }
}