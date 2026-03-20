package gestion;

import gestion.gestion.Equipe;
import gestion.modeles.CanardDeCombat;

public class Arene {
    public static void duel(Equipe e1, Equipe e2) {
        while (e1.estEncoreEnVie() && e2.estEncoreEnVie()) {
            CanardDeCombat c1 = e1.getCombattant();
            CanardDeCombat c2 = e2.getCombattant();
            
            c1.attaquer(c2);
            if (c2.estKO()) {
                e2.retirerCombattant();
            } else {
                c2.attaquer(c1);
                if (c1.estKO()) {
                    e1.retirerCombattant();
                }
            }
        }
        System.out.println("Vainqueur : " + (e1.estEncoreEnVie() ? e1.getNom() : e2.getNom()));
    }
}