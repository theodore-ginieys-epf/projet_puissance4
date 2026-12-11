
package sp4.modele;

import sp4.console.MainConsole;

public class Test1 {

    public static void main(String[] args) {

        Joueur alice = new Joueur("Alice", "rouge");

        System.out.println("Nom : " + alice.getNom());
        System.out.println("Couleur : " + alice.getCouleur());
        System.out.println("Jetons au départ : " + alice.getNombreJetons());

        alice.retirerJetonReserve();

        System.out.println("Jetons après retrait : " + alice.getNombreJetons());

        PlateauDeJeu plateau = new PlateauDeJeu();
        System.out.println("Première ligne disponible : "
        + plateau.trouverLigneDisponible(0));

        System.out.println("\nTest des limites :");
        System.out.println(plateau.estDansPlateau(0, 0));
        System.out.println(plateau.estDansPlateau(5, 6));
        System.out.println(plateau.estDansPlateau(6, 0));
        System.out.println(plateau.estDansPlateau(0, 7));

        System.out.println("\nPlateau vide :");
        MainConsole.afficherPlateau(plateau);

        plateau.getCellule(0, 0).placerJeton(new Jeton("rouge"));
        plateau.getCellule(1, 0).placerJeton(new Jeton("jaune"));

        System.out.println("\nAprès placement :");
        MainConsole.afficherPlateau(plateau);

        System.out.println("Ligne disponible colonne 1 : "
                + plateau.trouverLigneDisponible(0));
        
        // Remplir le reste de la première colonne
        for (int i = 0; i < 4; i++) {
            int ligne = plateau.trouverLigneDisponible(0);
            plateau.getCellule(ligne, 0).placerJeton(new Jeton("rouge"));
        }

        System.out.println("\nColonne complète :");
        MainConsole.afficherPlateau(plateau);

        System.out.println("Ligne disponible colonne 1 : "
                + plateau.trouverLigneDisponible(0));

        System.out.println("Ligne disponible colonne 2 : "
                + plateau.trouverLigneDisponible(1));
                
           
    }
    
}
