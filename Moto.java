package EX8;

public class Moto extends Vehicule {

    String type = "Sport";

    public Moto(int vitesse) {
        super(vitesse);
    }

    @Override
    public void demarrer() {
        System.out.println("Moto démarre rapidement");
    }

    public void faireRoueArriere() {
        System.out.println("Moto fait une roue arrière");
    }

    public void afficherTypeMoto() {
        System.out.println("Type moto = " + type);
    }
}
