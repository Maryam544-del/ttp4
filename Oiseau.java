package EX7;

public class Oiseau implements Volant {

    int altitude;

    @Override
    public void voler() {
        System.out.println("L'oiseau vole");
    }

    @Override
    public void atterrir() {
        altitude = 0;
        System.out.println("L'oiseau atterrit");
    }

    @Override
    public void changerAltitude(int altitude) {
        this.altitude = altitude;
        System.out.println("Altitude de l'oiseau : " + altitude);
    }

    public void migrer() {
        System.out.println("L'oiseau migre");
    }

    public void construireNid() {
        System.out.println("L'oiseau construit un nid");
    }
}