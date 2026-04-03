package partie2;

import partie1.CompteBancaire;

public class Banque {

    private String nom;
    private CompteBancaire[] comptes;
    private int nbActuels;

    // Editore By Anas Lafraoui37

    public Banque(String nom, int capacite) {
        this.nom = nom;
        this.comptes = new CompteBancaire[capacite];
        this.nbActuels = 0;
    }

    public void ajouterCompte(CompteBancaire c) {
        if (nbActuels < comptes.length) {
            comptes[nbActuels] = c;
            nbActuels++;
        }
    }

    // Editore By Anas Lafraoui37

    public void afficherTous() {
        for (int i = 0; i < nbActuels; i++) {
            comptes[i].afficher();
            System.out.println("--Editore-By---Anas-Lafraoui-37--------");
        }
    }
}