package tp2;

public class CompteBancaire {
	private int nomero;
	private String titulaire;
	private double solde;
	private double decouvertAutorise;
	private static int nbcompte= 0;
	private static double tauxInteretAnnuel= 0.03;
	public CompteBancaire(){
		this.nomero= ++nbcompte;
		this.titulaire= "";
		this.decouvertAutorise=0.0;
		this.solde= 0.0;
	}
	public CompteBancaire(String titulaire, double soldeInistial, double decouvertAutorise) {
		this.nomero= ++nbcompte;
		setTItulaire(titulaire);
		this.solde= soldeInistial;
		setDecouvertAutorise(decouvertAutorise);
	}
	public int getNomero(){return nomero;}
	public String getTitulaire() {return titulaire;}
	public  void setTItulaire(String titulaire) {
		if(titulaire != null && !titulaire.trim().isEmpty()) {
			this.titulaire = titulaire;
		}else {
			System.out.println("le nom nexite pas");
		}
	}
	public double getDouble() {return solde;}
	public double getDecouvertAutorise() {return decouvertAutorise;}
	public void setDecouvertAutorise(double decouvertAutorise) {
		if(decouvertAutorise >0)
			this.decouvertAutorise= decouvertAutorise;
		else System.out.println("le decouvert nest pas exite");
	}
	public void afiiche() {
		System.out.println("le nomero de compte:"+ nomero);
		System.out.println("titulaire:" +titulaire);
		System.out.println("solde:" +solde);
	}
	public void deposer(double mantant) {
		if(mantant > 0) {solde += mantant;}
		else System.out.println("Montant de dépôt invalide.");
	}
	public void retier(double mantant) {
		double x = solde + decouvertAutorise;
		if(mantant< 0) System.out.println("mantant invalide");
		if(mantant<= x) { solde -= mantant;
		System.out.println("Retrait de " + mantant+ " MAD effectué. Nouveau solde: " + solde + " MAD");
		}
		else System.out.println("manatant depasse la limite autorise ");
	}
	public void virmentVers(CompteBancaire autre, double montant) {
		if(montant <= 0) {System.out.println("Virement impossible: montant invalide.");}
		double x = this.solde + this.decouvertAutorise;
        if (montant <= x) {
            this.solde -= montant;
            autre.solde += montant;
            System.out.println("Virement de " + montant + " MAD du compte " + this.nomero + " vers le compte " + autre.nomero + " effectué.");
        } else {
            System.out.println("virment impossible: montant ou solde insuffisant.");}
        }
        public double calculSoldeavecInterne() {
        	double nouveauSolde = solde + (solde * tauxInteretAnnuel);
        	 System.out.println("Solde après intérêts (taux " + (tauxInteretAnnuel * 100) + "%): " + nouveauSolde + " MAD");
        	return nouveauSolde;
        }
        public double calculSoldeavecInterne(double bonus) {
        	 double tauxAvecBonus = tauxInteretAnnuel + bonus;
             double nouveauSolde = solde + (solde * tauxAvecBonus);
             System.out.println("Solde après intérêts (taux " + (tauxAvecBonus * 100) + "%): " + nouveauSolde + " MAD");
             return nouveauSolde;
        }
        
        public static int getNbcompte() {
            return nbcompte;
        }
        
        public static double getTauxInteretAnnuel() {
            return tauxInteretAnnuel;
        }
        
        public static void setTauxInteretAnnuel(double taux) {
            if (taux >= 0) {
                tauxInteretAnnuel = taux;
                System.out.println("Taux d'intérêt annuel modifié à " + (taux * 100) + "%");
            } else {
                System.out.println("Erreur: Le taux d'intérêt ne peut pas être négatif.");
            }
    }
		
}


