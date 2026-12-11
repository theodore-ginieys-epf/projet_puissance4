package sp4.modele;

public class Jeton {
    private final String couleur;

    public Jeton(String couleur) {
        if (!"rouge".equals(couleur) && !"jaune".equals(couleur)) {
            throw new IllegalArgumentException("Couleur invalide : " + couleur);
        }
        this.couleur = couleur;
    }

    public String getCouleur() {
        return couleur;
    }
}

//finit 