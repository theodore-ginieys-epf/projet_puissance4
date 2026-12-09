package sp4.modele;

public class CelluleDeGrille {
    private Jeton jeton;
    private boolean trouNoir;
    private boolean desintegrateur;

    public CelluleDeGrille() {
        jeton = null;
        trouNoir = false;
        desintegrateur = false;
    }

    public Jeton getJeton() { return jeton; }
    public boolean estOccupee() { return jeton != null; }

    void placerJeton(Jeton jeton) {
        if (jeton == null || this.jeton != null) {
            throw new IllegalStateException("Placement impossible.");
        }
        this.jeton = jeton;
    }

    Jeton retirerJeton() {
        Jeton ancien = jeton;
        jeton = null;
        return ancien;
    }

    public boolean aTrouNoir() { return trouNoir; }
    void placerTrouNoir() { trouNoir = true; }
    void retirerTrouNoir() { trouNoir = false; }

    public boolean aDesintegrateur() { return desintegrateur; }
    void placerDesintegrateur() { desintegrateur = true; }
    void retirerDesintegrateur() { desintegrateur = false; }
}
