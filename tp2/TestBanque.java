package tp2;

public class TestBanque {
	 public static void main(String[] args) {
		 	Banque marocBank = new Banque("Tejarri", 2300);
	        CompteBancaire c1 = new CompteBancaire("omaima ailai", 8888, 800);
	        CompteBancaire c2 = new CompteBancaire("mhmd ali", 24000, 200);
	        CompteBancaire c3 = new CompteBancaire("rokia baji", 6500, 300);        
	   
	        System.out.println("on ajuote des comptes:");
	        marocBank.ajouterCompte(c1);
	        marocBank.ajouterCompte(c2);
	        marocBank.ajouterCompte(c3);
	        
	        System.out.println("\n=== État initial ===");
	        marocBank.afficherTous();

	        System.out.println(" Operations");
	        c1.deposer(500);
	        c1.retier(500);
	        c2.virmentVers(c3, 800);
	        System.out.println("\n=== État après opérations ===");
	        marocBank.afficherTous();
	        System.out.println("=== Calcul des intérêts sur c2 ===");
	        c2.calculSoldeavecInterne();
	        c2.calculSoldeavecInterne(0.015);
   
	        System.out.println("\n=== Statistiques globales ===");
	        System.out.println("Nombre total de comptes créés: " + CompteBancaire.getNbcompte());
	        System.out.println("Taux d'intérêt annuel: " + (CompteBancaire.getTauxInteretAnnuel() * 100) + "%");
  }
}