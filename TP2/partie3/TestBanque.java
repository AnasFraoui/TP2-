package partie3;
import partie1.CompteBancaire;
import partie2.Banque;

public class TestBanque {


	public static void main(String[] args) {

        Banque b = new Banque("MarocBank", 1500);

                             // Editor By Anas Lafraoui37

        CompteBancaire c1 = new CompteBancaire("Anas", 1000, 500);
        CompteBancaire c2 = new CompteBancaire("Laf", 2000, 300);
        CompteBancaire c3 = new CompteBancaire("win", 1500, 400);

        b.ajouterCompte(c1);
        b.ajouterCompte(c2);
        b.ajouterCompte(c3);

                                     // Editor By Anas Lafraoui37

        c1.deposer(500);
        c1.retirer(1200);

        c2.virementVers(c3, 500);

        b.afficherTous();

                                                // Editor By Anas Lafraoui37

        System.out.println(c2.calculerSoldeAvecInterets());
        System.out.println(c2.calculerSoldeAvecInterets(0.015));

        System.out.println("Nb comptes: " + CompteBancaire.getNbComptes());
        System.out.println("Taux: " + CompteBancaire.getTauxInteret());
    }
}