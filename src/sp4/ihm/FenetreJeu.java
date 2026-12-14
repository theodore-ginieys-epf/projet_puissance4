/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package sp4.ihm;
import java.awt.GridLayout;
import javax.swing.JButton;
import sp4.modele.PlateauDeJeu;
import sp4.modele.Partie;
import sp4.modele.Joueur;
import sp4.modele.CelluleDeGrille;
/**
 *
 * @author augus
 */
public class FenetreJeu extends javax.swing.JFrame {
    private sp4.modele.Partie partie;
    private final JButton[] boutonsPose = new JButton[7];
private final CelluleGraphique[][] cases = new CelluleGraphique[6][7];
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FenetreJeu.class.getName());

    /**
     * Creates new form FenetreJeu
     */
   public FenetreJeu() {
    initComponents();

    getContentPane().removeAll();
    getContentPane().setLayout(null);

    panneauGrille.setLayout(new java.awt.GridLayout(6, 7));

    creerColonnes();
    construireGrille(new PlateauDeJeu());

    panneauCreation.setLayout(null);
    panneauJoueurs.setLayout(null);
    panneauPartie.setLayout(null);

    getContentPane().add(panneauColonnes);
    getContentPane().add(panneauGrille);
    getContentPane().add(panneauCreation);
    getContentPane().add(panneauJoueurs);
    getContentPane().add(panneauPartie);

    panneauColonnes.setBounds(20, 20, 490, 35);
    panneauGrille.setBounds(20, 60, 490, 420);

    panneauCreation.setBounds(530, 20, 320, 150);
    panneauJoueurs.setBounds(530, 180, 320, 180);
    panneauPartie.setBounds(530, 370, 320, 110);

    jLabel1.setBounds(10, 10, 120, 25);
    champRouge.setBounds(140, 10, 160, 25);

    jLabel2.setBounds(10, 45, 120, 25);
    champJaune.setBounds(140, 45, 160, 25);

    btnDemarrer.setBounds(65, 90, 190, 30);

    lblRouge.setBounds(10, 10, 300, 25);
    lblStockRouge.setBounds(10, 40, 300, 25);

    lblJaune.setBounds(10, 75, 300, 25);
    lblStockJaune.setBounds(10, 105, 300, 25);

    lblTour.setBounds(10, 145, 300, 25);

    jScrollPane1.setBounds(10, 10, 300, 90);

    txtMessage.setEditable(false);
    txtMessage.setLineWrap(true);
    txtMessage.setWrapStyleWord(true);

    setSize(900, 550);
    setResizable(false);
    setLocationRelativeTo(null);
}
    private void creerColonnes() {
    panneauColonnes.setLayout(new GridLayout(1, 7));

    for (int c = 0; c < 7; c++) {
        JButton b = new JButton(String.valueOf(c + 1));
        boutonsPose[c] = b;
        final int colonne = c;
b.addActionListener(e -> traiterPose(colonne));
        b.setEnabled(false);
        panneauColonnes.add(b);
    }
}

private void construireGrille(PlateauDeJeu plateau) {
    panneauGrille.removeAll();
    panneauGrille.setLayout(new GridLayout(6, 7));

    for (int l = 5; l >= 0; l--) {
        for (int c = 0; c < 7; c++) {
            CelluleGraphique b = new CelluleGraphique(
                    plateau.getCellule(l, c), l, c);

            cases[l][c] = b;
            b.addActionListener(e -> traiterCase(b.getLigne(), b.getColonne()));
            b.setEnabled(false);
            panneauGrille.add(b);
        }
    }

    panneauGrille.revalidate();
    panneauGrille.repaint();
}
private String stocks(Joueur j) {
    return j.getNombreJetons() + " jetons / "
            + j.getNombreDesintegrateurs() + " desintegrateur(s)";
}

private void rafraichirAffichage() {

    Joueur r = partie.getJoueur("rouge");
    Joueur j = partie.getJoueur("jaune");

    lblRouge.setText(r.getNom() + " (rouge)");
    lblJaune.setText(j.getNom() + " (jaune)");

    lblStockRouge.setText(stocks(r));
    lblStockJaune.setText(stocks(j));

    if ("victoire".equals(partie.getEtat())) {
        lblTour.setText("Victoire de " + partie.getGagnant().getNom());
    } else if ("nulle".equals(partie.getEtat())) {
        lblTour.setText("Match nul");
    } else {
        lblTour.setText("Au tour de " + partie.getJoueurCourant().getNom());
    }

        for (int l = 0; l < 6; l++) {
        for (int c = 0; c < 7; c++) {
            cases[l][c].actualiserIcone();
        }
    }

    actualiserCommandes();
}
private void traiterPose(int c) {

    String nom = partie.getJoueurCourant().getNom();

    boolean ok = partie.poserJeton(c);

    if (ok) {
        txtMessage.setText(nom + " a joue en colonne " + (c + 1));
    } else {
        txtMessage.setText("Pose refusee.");
    }

    rafraichirAffichage();
}

private void traiterCase(int l, int c) {

    Joueur joueur = partie.getJoueurCourant();

    CelluleDeGrille cible = partie.getPlateau().getCellule(l, c);

    if (!cible.estOccupee()) {
        return;
    }

    boolean ok;
    String action;

    if (joueur.getCouleur().equals(cible.getJeton().getCouleur())) {
        ok = partie.recupererJeton(l, c);
        action = " a recupere un jeton.";
    } else {
        ok = partie.desintegrerJeton(l, c);
        action = " a desintegre un jeton adverse.";
    }

    if (ok) {
        txtMessage.setText(joueur.getNom() + action);
    } else {
        txtMessage.setText("Action refusee.");
    }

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

            if (actif) {
                b.setCursor(java.awt.Cursor.getPredefinedCursor(
                        java.awt.Cursor.HAND_CURSOR));
            } else {
                b.setCursor(java.awt.Cursor.getDefaultCursor());
            }

            String aide = "Ligne " + (l + 1) + ", colonne " + (c + 1);

            if (actif) {
                if (aSoi) {
                    aide += " : recuperer";
                } else {
                    aide += " : desintegrer";
                }
            }

            b.setToolTipText(aide);
        }
    }
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panneauGrille = new javax.swing.JPanel();
        panneauCreation = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        champRouge = new javax.swing.JTextField();
        champJaune = new javax.swing.JTextField();
        btnDemarrer = new javax.swing.JButton();
        panneauJoueurs = new javax.swing.JPanel();
        lblRouge = new javax.swing.JLabel();
        lblStockRouge = new javax.swing.JLabel();
        lblJaune = new javax.swing.JLabel();
        lblStockJaune = new javax.swing.JLabel();
        lblTour = new javax.swing.JLabel();
        panneauPartie = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtMessage = new javax.swing.JTextArea();
        panneauColonnes = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Super puissance 4");

        javax.swing.GroupLayout panneauGrilleLayout = new javax.swing.GroupLayout(panneauGrille);
        panneauGrille.setLayout(panneauGrilleLayout);
        panneauGrilleLayout.setHorizontalGroup(
            panneauGrilleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 12, Short.MAX_VALUE)
        );
        panneauGrilleLayout.setVerticalGroup(
            panneauGrilleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 289, Short.MAX_VALUE)
        );

        jLabel1.setText("Nom Joueur 1");

        jLabel2.setText("Nom Joueur 2");

        champJaune.addActionListener(this::champJauneActionPerformed);

        btnDemarrer.setText("Démarrer la partie");
        btnDemarrer.addActionListener(this::btnDemarrerActionPerformed);

        javax.swing.GroupLayout panneauCreationLayout = new javax.swing.GroupLayout(panneauCreation);
        panneauCreation.setLayout(panneauCreationLayout);
        panneauCreationLayout.setHorizontalGroup(
            panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauCreationLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(champRouge)
                    .addComponent(champJaune))
                .addContainerGap())
            .addGroup(panneauCreationLayout.createSequentialGroup()
                .addGap(246, 246, 246)
                .addComponent(btnDemarrer)
                .addContainerGap(205, Short.MAX_VALUE))
        );
        panneauCreationLayout.setVerticalGroup(
            panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauCreationLayout.createSequentialGroup()
                .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(champRouge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(panneauCreationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(champJaune, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnDemarrer)
                .addContainerGap())
        );

        lblRouge.setText("joueur rouge");

        lblStockRouge.setText("stock rouge ");

        lblJaune.setText("joueur jaune");

        lblStockJaune.setText("stock jaune");

        lblTour.setText("Joueur courant");

        javax.swing.GroupLayout panneauJoueursLayout = new javax.swing.GroupLayout(panneauJoueurs);
        panneauJoueurs.setLayout(panneauJoueursLayout);
        panneauJoueursLayout.setHorizontalGroup(
            panneauJoueursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauJoueursLayout.createSequentialGroup()
                .addGroup(panneauJoueursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panneauJoueursLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblRouge))
                    .addGroup(panneauJoueursLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(lblStockRouge))
                    .addGroup(panneauJoueursLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panneauJoueursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblStockJaune)
                            .addComponent(lblJaune)))
                    .addGroup(panneauJoueursLayout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(lblTour)))
                .addContainerGap(176, Short.MAX_VALUE))
        );
        panneauJoueursLayout.setVerticalGroup(
            panneauJoueursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauJoueursLayout.createSequentialGroup()
                .addComponent(lblRouge)
                .addGap(26, 26, 26)
                .addComponent(lblStockRouge)
                .addGap(32, 32, 32)
                .addComponent(lblJaune)
                .addGap(26, 26, 26)
                .addComponent(lblStockJaune)
                .addGap(18, 18, 18)
                .addComponent(lblTour)
                .addGap(0, 27, Short.MAX_VALUE))
        );

        txtMessage.setColumns(20);
        txtMessage.setRows(5);
        jScrollPane1.setViewportView(txtMessage);

        javax.swing.GroupLayout panneauPartieLayout = new javax.swing.GroupLayout(panneauPartie);
        panneauPartie.setLayout(panneauPartieLayout);
        panneauPartieLayout.setHorizontalGroup(
            panneauPartieLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauPartieLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );
        panneauPartieLayout.setVerticalGroup(
            panneauPartieLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panneauPartieLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 25, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panneauColonnesLayout = new javax.swing.GroupLayout(panneauColonnes);
        panneauColonnes.setLayout(panneauColonnesLayout);
        panneauColonnesLayout.setHorizontalGroup(
            panneauColonnesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panneauColonnesLayout.setVerticalGroup(
            panneauColonnesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(panneauGrille, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panneauCreation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(panneauJoueurs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(panneauPartie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(409, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(297, 297, 297)
                    .addComponent(panneauColonnes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(298, 298, 298)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panneauGrille, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panneauCreation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(panneauJoueurs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(panneauPartie, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(72, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(165, 165, 165)
                    .addComponent(panneauColonnes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(166, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void champJauneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_champJauneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_champJauneActionPerformed

    private void btnDemarrerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDemarrerActionPerformed
String rouge = champRouge.getText().trim();
String jaune = champJaune.getText().trim();

if (rouge.isEmpty() || jaune.isEmpty()) {
    javax.swing.JOptionPane.showMessageDialog(this, "Saisissez deux noms.");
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


        // TODO add your handling code here:
    }//GEN-LAST:event_btnDemarrerActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FenetreJeu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDemarrer;
    private javax.swing.JTextField champJaune;
    private javax.swing.JTextField champRouge;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJaune;
    private javax.swing.JLabel lblRouge;
    private javax.swing.JLabel lblStockJaune;
    private javax.swing.JLabel lblStockRouge;
    private javax.swing.JLabel lblTour;
    private javax.swing.JPanel panneauColonnes;
    private javax.swing.JPanel panneauCreation;
    private javax.swing.JPanel panneauGrille;
    private javax.swing.JPanel panneauJoueurs;
    private javax.swing.JPanel panneauPartie;
    private javax.swing.JTextArea txtMessage;
    // End of variables declaration//GEN-END:variables
}
