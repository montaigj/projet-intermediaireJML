package gestion.modeles;

public class CanardClassique extends CanardDeCombat {

    public CanardClassique(String nom, int pvMax, int atk) {
        super(nom, pvMax, atk);
    }

    public CanardClassique(String nom) {
        this(nom, 80, 8);
    }

    @Override
    public String getType() {
        return "Normal";
    }

    @Override
    public void attaquer(CanardDeCombat cible) {
        double mult = cible.etreAttaquePar(this);
        cible.subirDegats((int)(getAtk() * mult));
    }

    @Override
    public String toString() {
        return super.toString() + " [Normal]";
    }
}