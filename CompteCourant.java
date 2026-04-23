package EX3;

public class CompteCourant extends Compte {

    private double decouvertAutorise = 500;

    public CompteCourant(double solde) {
        super(solde);
    }

    public boolean autoriserDecouvert(double montant) {
        return (solde - montant) >= -decouvertAutorise;
    }
    
    public void retirer(double montant) {
        if (autoriserDecouvert(montant)) {
            solde -= montant;
            System.out.println("Retrait effectué");
        } else {
            System.out.println("Découvert dépassé !");
        }
    }

    public double calculerFrais() {
        return solde < 0 ? 10 : 0;
    }
    public void afficher() {
        System.out.println("Compte Courant");
        System.out.println("Solde = " + solde);
        System.out.println("Découvert autorisé = " + decouvertAutorise);
    }
}
