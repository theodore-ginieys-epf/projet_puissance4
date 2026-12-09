package sp4.ihm;

import javax.swing.SwingUtilities;

public class MainGraphique {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FenetreJeu().setVisible(true));
    }
}
