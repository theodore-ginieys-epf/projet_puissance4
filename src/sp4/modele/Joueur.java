
package sp4.modele;

import java.util.ArrayList;

public class Joueur {
    private String nom;
    private String couleur;
    private ArrayList<Jeton> reserve;
    private int nombreDesintegrateurs = 0;

    public Joueur(String nom, String couleur) {
        this.nom = nom;
        this.couleur = couleur;
        this.reserve = new ArrayList<>();

        for (int i = 0; i < 24; i++) {
            reserve.add(new Jeton(couleur));
        }
    }

    public String getNom() {
        return nom;
    }

    public String getCouleur() {
        return couleur;
    }

    public int getNombreJetons() {
        return reserve.size();
    }

        public Jeton retirerJetonReserve() {
        if (reserve.isEmpty()) {
            return null;
        }
        return reserve.remove(reserve.size() - 1);
    }

    public void remettreEnReserve(Jeton jeton) {
        if (jeton != null && jeton.getCouleur().equals(couleur)) {
            reserve.add(jeton);
        }
    }
    public int getNombreDesintegrateurs() {
    return nombreDesintegrateurs;
}

public void gagnerDesintegrateur() {
    nombreDesintegrateurs++;
}

public void depenserDesintegrateur() {
    if (nombreDesintegrateurs > 0) {
        nombreDesintegrateurs--;
    }
}
}
