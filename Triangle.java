package EX5;

public class Triangle extends Figure {

    private double base = 5;
    private double hauteur = 4;

    @Override
    public void dessiner() {
        System.out.println("Dessiner un triangle");
    }

    public double calculerPerimetre() {
        return base + base + base; // simple exemple
    }

    public double calculerSurface() {
        return (base * hauteur) / 2;
    }
}
