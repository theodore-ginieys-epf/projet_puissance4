package sp4.ihm;

import java.awt.*;
import javax.swing.*;
import sp4.modele.*;

public class FenetreJeu extends JFrame {
    private Partie partie;
    private final JButton[] boutonsPose = new JButton[7];
    private final CelluleGraphique[][] cases = new CelluleGraphique[6][7];

    private final JPanel panneauColonnes = new JPanel();
    private final JPanel panneauGrille = new JPanel();
    private final JPanel panneauCreation = new JPanel();
    private final JPanel panneauJoueurs = new JPanel();
    private final JPanel panneauPartie = new JPanel();
    private final JTextField champRouge = new JTextField(12);
    private final JTextField champJaune = new JTextField(12);
    private final JLabel lblRouge = new JLabel("Joueur rouge");
    private final JLabel lblStockRouge = new JLabel("24 jetons / 0 désintégrateur");
    private final JLabel lblJaune = new JLabel("Joueur jaune");
    private final JLabel lblStockJaune = new JLabel("24 jetons / 0 désintégrateur");
    private final JLabel lblTour = new JLabel("En attente du démarrage");
    private final JTextArea txtMessage = new JTextArea(5, 22);
    private final JButton btnDemarrer = new JButton("Démarrer la partie");

    public FenetreJeu() {
        super("Super Puissance 4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));
        panneauColonnes.setPreferredSize(new Dimension(560, 36));
        panneauGrille.setPreferredSize(new Dimension(560, 468));
        JPanel gauche = new JPanel(new BorderLayout(4, 4));
        gauche.add(panneauColonnes, BorderLayout.NORTH);
        gauche.add(panneauGrille, BorderLayout.CENTER);
        add(gauche, BorderLayout.CENTER);

        JPanel droite = new JPanel();
        droite.setLayout(new BoxLayout(droite, BoxLayout.Y_AXIS));
        panneauCreation.setBorder(BorderFactory.createTitledBorder("Création de la partie"));
        panneauCreation.setLayout(new GridLayout(3, 2, 5, 5));
        panneauCreation.add(new JLabel("Nom joueur rouge :"));
        panneauCreation.add(champRouge);
        panneauCreation.add(new JLabel("Nom joueur jaune :"));
        panneauCreation.add(champJaune);
        panneauCreation.add(new JLabel(""));
        panneauCreation.add(btnDemarrer);

        panneauJoueurs.setBorder(BorderFactory.createTitledBorder("Infos joueurs"));
        panneauJoueurs.setLayout(new GridLayout(4, 1, 4, 4));
        panneauJoueurs.add(lblRouge); panneauJoueurs.add(lblStockRouge);
        panneauJoueurs.add(lblJaune); panneauJoueurs.add(lblStockJaune);

        panneauPartie.setBorder(BorderFactory.createTitledBorder("Infos jeu"));
        panneauPartie.setLayout(new BorderLayout(4, 4));
        panneauPartie.add(lblTour, BorderLayout.NORTH);
        txtMessage.setEditable(false);
        txtMessage.setLineWrap(true);
        txtMessage.setWrapStyleWord(true);
        panneauPartie.add(new JScrollPane(txtMessage), BorderLayout.CENTER);

        droite.add(panneauCreation);
        droite.add(panneauJoueurs);
        droite.add(panneauPartie);
        add(droite, BorderLayout.EAST);

        panneauJoueurs.setVisible(false);
        panneauPartie.setVisible(false);
        creerColonnes();
        construireGrille(new PlateauDeJeu());
        btnDemarrer.addActionListener(e -> demarrer());
        pack();
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
    }

    private void creerColonnes() {
        panneauColonnes.setLayout(new GridLayout(1, 7, 3, 0));
        for (int c = 0; c < 7; c++) {
            JButton b = new JButton(String.valueOf(c + 1));
            boutonsPose[c] = b;
            b.setEnabled(false);
            final int colonne = c;
            b.addActionListener(e -> traiterPose(colonne));
            panneauColonnes.add(b);
        }
    }

    private void construireGrille(PlateauDeJeu plateau) {
        panneauGrille.removeAll();
        panneauGrille.setLayout(new GridLayout(6, 7, 2, 2));
        for (int l = 5; l >= 0; l--) {
            for (int c = 0; c < 7; c++) {
                CelluleGraphique b = new CelluleGraphique(plateau.getCellule(l, c), l, c);
                cases[l][c] = b;
                b.setEnabled(false);
                b.addActionListener(e -> traiterCase(b.getLigne(), b.getColonne()));
                panneauGrille.add(b);
            }
        }
        panneauGrille.revalidate();
        panneauGrille.repaint();
    }

    private void demarrer() {
        String rouge = champRouge.getText().trim();
        String jaune = champJaune.getText().trim();
        if (rouge.isEmpty() || jaune.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Saisissez deux noms.");
            return;
        }
        partie = new Partie(rouge, jaune, new java.util.Random());
        construireGrille(partie.getPlateau());
        champRouge.setEditable(false);
        champJaune.setEditable(false);
        btnDemarrer.setEnabled(false);
        panneauJoueurs.setVisible(true);
        panneauPartie.setVisible(true);
        txtMessage.setText("La partie commence.");
        rafraichirAffichage();
        pack();
    }

    private String stocks(Joueur j) {
        return j.getNombreJetons() + " jetons / "
                + j.getNombreDesintegrateurs() + " désintégrateur(s)";
    }

    private void rafraichirAffichage() {
        Joueur r = partie.getJoueur("rouge"), j = partie.getJoueur("jaune");
        lblRouge.setText(r.getNom() + " (rouge)");
        lblJaune.setText(j.getNom() + " (jaune)");
        lblStockRouge.setText(stocks(r));
        lblStockJaune.setText(stocks(j));
        if ("victoire".equals(partie.getEtat()))
            lblTour.setText("Victoire de " + partie.getGagnant().getNom());
        else if ("nulle".equals(partie.getEtat())) lblTour.setText("Match nul");
        else lblTour.setText("Au tour de " + partie.getJoueurCourant().getNom());
        for (CelluleGraphique[] rangee : cases)
            for (CelluleGraphique b : rangee) b.actualiserIcone();
        actualiserCommandes();
    }

    private void traiterPose(int c) {
        if (partie == null) return;
        String nom = partie.getJoueurCourant().getNom();
        boolean ok = partie.poserJeton(c);
        txtMessage.setText(ok ? nom + " a posé en colonne " + (c + 1) : "Pose refusée.");
        rafraichirAffichage();
    }

    private void traiterCase(int l, int c) {
        if (partie == null) return;
        Joueur joueur = partie.getJoueurCourant();
        CelluleDeGrille cible = partie.getPlateau().getCellule(l, c);
        if (!cible.estOccupee()) return;
        boolean aSoi = joueur.getCouleur().equals(cible.getJeton().getCouleur());
        boolean ok = aSoi ? partie.recupererJeton(l, c) : partie.desintegrerJeton(l, c);
        String action = aSoi ? " a récupéré un jeton." : " a désintégré un jeton adverse.";
        txtMessage.setText(ok ? joueur.getNom() + action : "Action refusée.");
        rafraichirAffichage();
    }

    private void actualiserCommandes() {
        boolean enCours = "en cours".equals(partie.getEtat());
        Joueur j = partie.getJoueurCourant();
        PlateauDeJeu p = partie.getPlateau();
        for (int c = 0; c < 7; c++) {
            boolean poser = enCours && j.getNombreJetons() > 0
                    && p.trouverLigneDisponible(c) >= 0;
            boutonsPose[c].setEnabled(poser);
            for (int l = 0; l < 6; l++) {
                CelluleDeGrille cellule = p.getCellule(l, c);
                boolean occupee = cellule.estOccupee();
                boolean aSoi = occupee && j.getCouleur().equals(
                        cellule.getJeton().getCouleur());
                boolean actif = enCours && occupee
                        && (aSoi || j.getNombreDesintegrateurs() > 0);
                CelluleGraphique b = cases[l][c];
                b.setEnabled(actif);
                b.setCursor(Cursor.getPredefinedCursor(actif
                        ? Cursor.HAND_CURSOR : Cursor.DEFAULT_CURSOR));
                String aide = "Ligne " + (l + 1) + ", colonne " + (c + 1);
                if (actif) aide += aSoi ? " : récupérer" : " : désintégrer";
                b.setToolTipText(aide);
            }
        }
    }
}
