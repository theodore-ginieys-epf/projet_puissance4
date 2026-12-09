package sp4.modele;

import java.util.ArrayList;

public class Joueur {
    private final String nom;
    private final String couleur;
    private final ArrayList<Jeton> reserve = new ArrayList<>();
    private int nombreDesintegrateurs;

    public Joueur(String nom, String couleur) {
        this.nom = nom;
        this.couleur = couleur;
        for (int i = 0; i < 24; i++) {
            reserve.add(new Jeton(couleur));
        }
        nombreDesintegrateurs = 0;
    }

    public String getNom() { return nom; }
    public String getCouleur() { return couleur; }
    public int getNombreJetons() { return reserve.size(); }

    Jeton retirerJetonReserve() {
        if (reserve.isEmpty()) return null;
        return reserve.remove(reserve.size() - 1);
    }

    void remettreEnReserve(Jeton jeton) {
        if (jeton != null && couleur.equals(jeton.getCouleur())) reserve.add(jeton);
    }

    public int getNombreDesintegrateurs() { return nombreDesintegrateurs; }
    void gagnerDesintegrateur() { nombreDesintegrateurs++; }
    void depenserDesintegrateur() {
        if (nombreDesintegrateurs > 0) nombreDesintegrateurs--;
    }
}
