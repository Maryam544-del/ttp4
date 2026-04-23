package EX8;

public class VoitureElectrique extends Vehicule implements Electrique {

    int autonomie = 100;

    public VoitureElectrique(int vitesse) {
        super(vitesse);
    }

    @Override
    public void demarrer() {
        System.out.println("Voiture électrique démarre silencieusement");
    }

    @Override
    public void charger() {
        System.out.println("Voiture en charge");
    }

    @Override
    public void verifierBatterie() {
        System.out.println("Batterie OK");
    }

    public void afficherAutonomie() {
        System.out.println("Autonomie = " + autonomie + "%");
    }

    public void optimiserConsommation() {
        autonomie += 10;
        System.out.println("Consommation optimisée");
    }
}
