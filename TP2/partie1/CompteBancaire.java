package partie1;

public class CompteBancaire {

    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    private static int nbComptes;
    private static double tauxInteret = 0.03;

    // Editore By Anas Lafraoui37

    public CompteBancaire() {
        nbComptes++;
        this.numero = nbComptes;
        this.titulaire = "";
        this.solde = 0;
        this.decouvertAutorise = 0;
    }

                               // Editore By Anas Lafraoui37

    public CompteBancaire(String titulaire, double solde, double decouvertAutorise) {
        nbComptes++;
        this.numero = nbComptes;
        this.titulaire = titulaire;
        this.solde = solde;
        this.decouvertAutorise = decouvertAutorise;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        if (titulaire != null && !titulaire.isEmpty()) {
            this.titulaire = titulaire;
        }
    }

    public double getSolde() {
        return solde;
    }

    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public void setDecouvertAutorise(double decouvertAutorise) {
        if (decouvertAutorise >= 0) {
            this.decouvertAutorise = decouvertAutorise;
        }
    }

    // Editore By Anas Lafraoui37

    public void afficher() {
        System.out.println("Numero: " + numero);
        System.out.println("Titulaire: " + titulaire);
        System.out.println("Solde: " + solde);
        System.out.println("Decouvert: " + decouvertAutorise);
    }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            System.out.println("Montant de dépôt invalide.");
        }
    }

    public void retirer(double montant) {
        if (montant > 0 && montant <= solde + decouvertAutorise) {
            solde -= montant;
        } else {
            System.out.println("Retrait refusé.");
        }
    }

    public void virementVers(CompteBancaire autre, double montant) {
        if (montant > 0 && montant <= solde + decouvertAutorise) {
            this.retirer(montant);
            autre.deposer(montant);
        } else {
            System.out.println("Virement impossible : montant ou solde insuffisant.");
        }
    }

    public double calculerSoldeAvecInterets() {
        return solde + (solde * tauxInteret);
    }

    public double calculerSoldeAvecInterets(double bonus) {
        return solde + (solde * (tauxInteret + bonus));
    }

    // Editore By Anas Lafraoui37

    public static int getNbComptes() {
        return nbComptes;
    }

    public static double getTauxInteret() {
        return tauxInteret;
    }

    public static void setTauxInteret(double taux) {
        if (taux >= 0) {
            tauxInteret = taux;
        }
    }
}