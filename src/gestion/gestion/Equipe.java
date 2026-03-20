package gestion.gestion;

import java.util.ArrayList;
import java.util.List;

import gestion.modeles.CanardDeCombat;

public class Equipe {
    private String nom;
    private List<CanardDeCombat> combattants;
    
    public Equipe(String nom) {
        this.nom = nom;
        this.combattants = new ArrayList<>();
    }
    
    public void ajouterCombattant(CanardDeCombat c) {
        combattants.add(c);
    }
    
    public CanardDeCombat getCombattant() {
        if (combattants.isEmpty()) {
            return null;
        }
        return combattants.get(0);
    }
    
    public void retirerCombattant() {
        if (!combattants.isEmpty()) {
            combattants.remove(0);
        }
    }
    
    public boolean estEncoreEnVie() {
        return !combattants.isEmpty();
    }
    
    public String getNom() {
        return nom;
    }
}
