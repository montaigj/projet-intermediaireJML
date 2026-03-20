package gestion.interfaces;

public interface CanardConfus {
    boolean estConfus();
    
    void devenirConfus(int tours);     // ex: confus pendant 2–5 tours
    
    boolean rateSonAttaque();          // 50% de chance de rater ou s'auto-frapper
    
    void finTourConfusion();           // décompte tours restants
}