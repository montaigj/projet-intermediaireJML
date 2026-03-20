import gestion.gestion.Arene;
import gestion.gestion.Equipe;
import gestion.modeles.CanardClassique;
import gestion.modeles.CanardDeCombat;
import gestion.modeles.CanardEau;
import gestion.modeles.CanardFeu;
import gestion.modeles.CanardPlante;

public class Main{
    public static void main(String[] args) {
        // Créer deux équipes
        Equipe equipe1 = new Equipe("Équipe Feu");
        Equipe equipe2 = new Equipe("Équipe Eau");
        
        // Ajouter des combattants à l'équipe 1
        CanardDeCombat canard1 = new CanardFeu("Canard Flamme", 100, 12, 1.5);
        canard1.setSurnom("Brasero");
        equipe1.ajouterCombattant(canard1);
        
        CanardDeCombat canard2 = new CanardClassique("Canard Classique");
        canard2.setSurnom("Normal");
        equipe1.ajouterCombattant(canard2);
        
        CanardDeCombat canard3 = new CanardPlante("Canard Plante");
        canard3.setSurnom("Photosynthèse");
        equipe1.ajouterCombattant(canard3);
        
        // Ajouter des combattants à l'équipe 2
        CanardDeCombat canard4 = new CanardEau("Canard Eau", 110, 11, 60);
        canard4.setSurnom("Tsunami");
        equipe2.ajouterCombattant(canard4);
        
        CanardDeCombat canard5 = new CanardClassique("Canard Classique 2");
        canard5.setSurnom("Généraliste");
        equipe2.ajouterCombattant(canard5);
        
        CanardDeCombat canard6 = new CanardFeu("Canard Feu 2", 95, 13, 1.2);
        canard6.setSurnom("Flamme");
        equipe2.ajouterCombattant(canard6);
        
        // Afficher les équipes
        System.out.println("=== DÉBUT DU TOURNOI ===\n");
        System.out.println(equipe1.getNom() + " vs " + equipe2.getNom());
        System.out.println();
        
        // Lancer le duel
        Arene.duel(equipe1, equipe2);
    }
}
