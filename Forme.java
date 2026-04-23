package EX6;

public abstract class Forme {
	public abstract double calculerSurface();

    public void afficherDescription() {
        System.out.println("Ceci est une forme géométrique");
    }

    public void comparerSurface(Forme f) {
        if (this.calculerSurface() > f.calculerSurface()) {
            System.out.println("Cette forme est plus grande");
        } else if (this.calculerSurface() < f.calculerSurface()) {
            System.out.println("L'autre forme est plus grande");
        } else {
            System.out.println("Les deux formes ont la même surface");
        }
    }
}
