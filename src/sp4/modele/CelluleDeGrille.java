package sp4.modele;

public class CelluleDeGrille {
    private Jeton jeton;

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
}
