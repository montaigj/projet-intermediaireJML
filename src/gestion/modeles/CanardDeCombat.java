package gestion.modeles;

public abstract class CanardDeCombat {
    // Attributs privés d'instance
    private final String nom;           // nom d'espèce (ex: "Canard Flamme")
    private String surnom;               // surnom du dresseur (ex: "Gérard")
    private final int pvMax;              // points de vie maximum
    private int pvActuels;                 // points de vie courants
    private int atk;                        // puissance d'attaque de base
    
    // Attributs statiques
    private static int nbCanardsCrees = 0;   // compteur global
    public static final int ATK_MIN = 1;      // constante (vaut 1)
    
    // Constructeur avec validation
    public CanardDeCombat(String nom, int pvMax, int atk) {
        // Validation des paramètres
        if (pvMax <= 0) {
            throw new IllegalArgumentException("Erreur : pvMax doit être > 0 (reçu: " + pvMax + ")");
        }
        if (atk < ATK_MIN) {
            throw new IllegalArgumentException("Erreur : atk doit être >= " + ATK_MIN + " (reçu: " + atk + ")");
        }
        
        // Initialisation des attributs
        this.nom = nom;
        this.surnom = nom;           // surnom = nom par défaut
        this.pvMax = pvMax;
        this.pvActuels = pvMax;       // PV actuels = PV max au départ
        this.atk = atk;
        
        // Incrémentation du compteur global
        nbCanardsCrees++;
    }
    
    // Getters pour tous les attributs
    public String getNom() {
        return nom;
    }
    
    public String getSurnom() {
        return surnom;
    }
    
    public int getPvMax() {
        return pvMax;
    }
    
    public int getPvActuels() {
        return pvActuels;
    }
    
    public int getAtk() {
        return atk;
    }
    
    public static int getNbCanardsCrees() {
        return nbCanardsCrees;
    }
    
    // Setter pour surnom uniquement
    public void setSurnom(String surnom) {
        this.surnom = surnom;
    }
    
    // Vérifie si le canard est KO
    public boolean estKO() {
        return pvActuels <= 0;
    }
    
    // Subit des dégâts (minimum 0)
    public void subirDegats(int degats) {
        pvActuels = Math.max(0, pvActuels - degats);
        
        // Affichage formaté comme demandé
        System.out.println(surnom + " subit " + degats + " dégâts ! (PV: " + 
                          pvActuels + "/" + pvMax + ")");
    }
    
    protected void setPvActuels(int pv) {
        if (pv > this.pvMax) this.pvActuels = this.pvMax;
        else if (pv < 0) this.pvActuels = 0;
        else this.pvActuels = pv;
    }
    // Soigne complètement le canard
    public void soigner() {
        pvActuels = pvMax;
        System.out.println(surnom + " est soigné ! (PV: " + pvActuels + "/" + pvMax + ")");
    }
    
    // Représentation textuelle du canard
    @Override
    public String toString() {
        return "[" + getType() + "] " + nom + " «" + surnom + "» " +
               "(PV: " + pvActuels + "/" + pvMax + " | ATK: " + atk + ")";
    }
    
    // Méthode abstraite : chaque sous-classe doit définir son type
    public abstract String getType();
    
    // Méthode de combat (sera implémentée avec le double dispatch)
    public abstract void attaquer(CanardDeCombat cible);
    
    // Méthodes pour le double dispatch (à implémenter dans les sous-classes)
    public double etreAttaquePar(CanardFeu attaquant) {
        return 1.0;    // par défaut
    }
    
    public double etreAttaquePar(CanardEau attaquant) {
        return 1.0;
    }
    
    public double etreAttaquePar(CanardPlante attaquant) {
        return 1.0;
    }
    
    public double etreAttaquePar(CanardClassique attaquant) {
        return 1.0;
    }
    
    // Méthode utilitaire pour effectuer l'attaque (protégée pour être utilisée par les sous-classes)
    protected void effectuerAttaque(CanardDeCombat cible, double multiplicateur) {
        int degats = (int)(this.atk * multiplicateur);
        System.out.println(this.surnom + " attaque " + cible.getSurnom() + 
                          " ! (" + this.getType() + " → " + cible.getType() + 
                          " : x" + multiplicateur + ") - " + degats + " dégâts");
        cible.subirDegats(degats);
    }
}