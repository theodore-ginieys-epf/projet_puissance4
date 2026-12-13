package sp4.modele;

public class CelluleDeGrille {
    private Jeton jeton;
    private boolean trouNoir = false;
    private boolean desintegrateur = false;
    public CelluleDeGrille() {
        jeton = null;
    }

    public Jeton getJeton() {
        return jeton;
    }
    

    public boolean estOccupee() {
        return jeton != null;
    }

    public void placerJeton(Jeton jeton) {
        if (jeton == null || this.jeton != null) {
            throw new IllegalStateException("Placement impossible.");
        }
        this.jeton = jeton;
    }
    public boolean aTrouNoir() {
        return trouNoir;
    }

    public void placerTrouNoir() {
        trouNoir = true;
    }

    public void retirerTrouNoir() {
        trouNoir = false;
    }
    public Jeton retirerJeton() {
    Jeton ancienJeton = jeton;
    jeton = null;
    return ancienJeton;
}
    public boolean aDesintegrateur() {
    return desintegrateur;
}

public void placerDesintegrateur() {
    desintegrateur = true;
}

public void retirerDesintegrateur() {
    desintegrateur = false;
}
}