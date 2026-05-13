package tp2;

public class Banque {
	String nom;
	CompteBancaire[] comptes;
	int nbActual;

public Banque(String nom, int capaciteMax) {
	this.nom = nom;
	this.comptes = new CompteBancaire[capaciteMax];
	this.nbActual=0;
}
public void ajouterCompte(CompteBancaire c) {
	 if (nbActual < comptes.length) {
         comptes[nbActual] = c;
         nbActual++;
         System.out.println("Compte N°" + c.getNomero() + " ajouté à la banque " + nom);
	} else { System.out.println("Impossible d'ajouter le compte: capacité maximale atteinte.");}
}
public void afficherTous() {
    System.out.println(" Banque " + nom + " - Liste des comptes");
    if (nbActual == 0) {
        System.out.println("Aucun compte dans cette banque.");
    } else {
        for (int i = 0; i < nbActual; i++) {
            comptes[i].afiiche();
        }
    }
}
}
	
