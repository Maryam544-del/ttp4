package EX_2;


public class Voiture extends Vehicule{
	int nombrePortes;
    String carburant;
    
    public Voiture(String marque, int nombrePortes, String carburant) {
        super(marque);
        this.nombrePortes = nombrePortes;
        this.carburant = carburant;
    }
    
    void afficherDetails() {
        System.out.println("Marque : " + marque);
        System.out.println("Portes : " + nombrePortes);
        System.out.println("Carburant : " + carburant);
    }

    void klaxonner() {
        System.out.println("Tot tot !");
    }

    
}
