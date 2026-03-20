package gestion.modeles;

public class CanardPlante extends CanardDeCombat {

    public CanardPlante(String nom, int pvMax, int atk) {
        super(nom, pvMax, atk);
    }

    public CanardPlante(String nom) {
        this(nom, 100, 10); // Constructeur chaîné
    }

    @Override
    public String getType() {
        return "Plante";
    }

    // La méthode spécifique demandée
    public void regenerer() {
        int soin = (int) (getPvMax() * 0.10); // 10% des PV max
        setPvActuels(getPvActuels() + soin);
        System.out.println(getSurnom() + " utilise Photosynthèse : +" + soin + " PV");
    }

    @Override
    public void attaquer(CanardDeCombat cible) {
        double mult = cible.etreAttaquePar(this);
        cible.subirDegats((int)(getAtk() * mult));
        this.regenerer(); // On appelle la régénération après l'attaque
    }

    @Override
    public String toString() {
        return super.toString() + " [Capacité: Régénération]";
    }

    // Double Dispatch pour la table des types
    @Override
    public double etreAttaquePar(CanardFeu a) {
        return 2.0;
    }

    @Override
    public double etreAttaquePar(CanardEau a) {
        return 0.5;
    }

    @Override
    public double etreAttaquePar(CanardPlante a) {
        return 0.5;
    }
}