package EX7;

public class Avion implements Volant {

    private int altitude;

    @Override
    public void voler() {
        System.out.println("L'avion décolle et vole");
    }

    @Override
    public void atterrir() {
        altitude = 0;
        System.out.println("L'avion atterrit");
    }

    @Override
    public void changerAltitude(int altitude) {
        this.altitude = altitude;
        System.out.println("Altitude de l'avion : " + altitude);
    }
    
    public void embarquerPassagers() {
        System.out.println("Les passagers embarquent");
    }

    public void afficherAltitude() {
        System.out.println("Altitude actuelle : " + altitude);
    }
}