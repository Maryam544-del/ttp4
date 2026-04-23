package EX9;

public class DocumentNumerique extends Document implements Consultable {

    private String format;
    private double tailleFichier;

    public DocumentNumerique(int id, String titre, String auteur, String format, double taille) {
        super(id, titre, auteur);
        this.format = format;
        this.tailleFichier = taille;
    }

    @Override
    public int calculerDureeEmpruntMax() {
        return 0; 
    }

    @Override
    public void consulter() {
        System.out.println("Consultation du document numérique");
    }

    @Override
    public void afficherResume() {
        afficherInformations();
        System.out.println("Format: " + format);
    }

    public void telecharger() {
        System.out.println("Téléchargement...");
    }

    public void afficherTaille() {
        System.out.println("Taille: " + tailleFichier + " MB");
    }
}
