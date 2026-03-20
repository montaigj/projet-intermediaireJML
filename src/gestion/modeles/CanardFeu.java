package gestion.modeles;

public class CanardFeu extends CanardDeCombat {
    private double intensiteFlamme;

    // Constructeur complet
    public CanardFeu(String nom, int pvMax, int atk, double intensite) {
        super(nom, pvMax, atk); // Appel constructeur parent
        this.intensiteFlamme = intensite;
    }

    // Constructeur simplifié (Chaînage via this)
    public CanardFeu(String nom, int pvMax, int atk) {
        this(nom, pvMax, atk, 1.0); // Appel du constructeur complet avec valeur par défaut
    }

    @Override
    public String getType() {
        return "Feu";
    }

    @Override
    public void attaquer(CanardDeCombat cible) {
        double mult = cible.etreAttaquePar(this);
        int degats = (int) (getAtk() * mult * intensiteFlamme);
        System.out.println(getSurnom() + " lance une attaque de feu !");
        cible.subirDegats(degats);
    }

    @Override
    public String toString() {
        // super.toString() récupère les infos de base, on ajoute la spécificité
        return super.toString() + " [Intensité: " + intensiteFlamme + "]";
    }

    // Table des multiplicateurs (A.2)
    @Override
    public double etreAttaquePar(CanardFeu a) {
        return 0.5;
    }

    @Override
    public double etreAttaquePar(CanardEau a) {
        return 2.0;
    }

    @Override
    public double etreAttaquePar(CanardPlante a) {
        return 0.5;
    }
}