package EX3;

public class CompteEpargne extends Compte {

    private double taux = 0.03; 

    public CompteEpargne(double solde) {
        super(solde);
    }

    public double calculerInterets() {
        return solde * taux;
    }

    public void ajouterInterets() {
        solde += calculerInterets();
    }
    
    public void afficher() {
        System.out.println("Compte Épargne");
        System.out.println("Solde = " + solde);
        System.out.println("Taux = " + taux);
        System.out.println("Intérêts = " + calculerInterets());
    }
}
