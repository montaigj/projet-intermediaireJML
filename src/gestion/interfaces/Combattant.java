package gestion.interfaces;

public interface Combattant {
    void attaquer(Combattant cible);
    
    void subirDegats(int degats);
    
    boolean estKO();
    
    int getPvActuels();
    
    int getPvMax();
    
    String getSurnom();
    
    String getType();      
}