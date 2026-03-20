package gestion.modeles;

public class CanardEau extends CanardDeCombat {
    private int pressionJet;

    public CanardEau(String nom, int pvMax, int atk, int pression) {
        super(nom, pvMax, atk);
        this.pressionJet = pression;
    }

    public CanardEau(String nom, int pvMax, int atk) {
        this(nom, pvMax, atk, 50);
    }

    @Override
    public String getType() {
        return "Eau";
    }

    @Override
    public void attaquer(CanardDeCombat cible) {
        double mult = cible.etreAttaquePar(this);
        System.out.println(getSurnom() + " : Jet d'eau (pression: " + pressionJet + ") !");
        cible.subirDegats((int)(getAtk() * mult));
    }

    @Override
    public String toString() {
        return super.toString() + " [Pression: " + pressionJet + "]";
    }

    // Table des multiplicateurs
    @Override
    public double etreAttaquePar(CanardFeu a) {
        return 0.5;
    }

    @Override
    public double etreAttaquePar(CanardEau a) {
        return 0.5;
    }

    @Override
    public double etreAttaquePar(CanardPlante a) {
        return 2.0;
    }
}