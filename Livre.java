package EX9;

public class Livre extends Document implements Empruntable {

    private int nombreDePages;
    private String genre;

    public Livre(int id, String titre, String auteur, int pages, String genre) {
        super(id, titre, auteur);
        this.nombreDePages = pages;
        this.genre = genre;
    }

    @Override
    public int calculerDureeEmpruntMax() {
        return 21;
    }

    @Override
    public boolean estDisponible() {
        return disponible;
    }

    @Override
    public void reserver() {
        System.out.println("Livre réservé");
    }

    public void afficherDetails() {
        afficherInformations();
        System.out.println("Pages: " + nombreDePages);
        System.out.println("Genre: " + genre);
    }

    public void recommander() {
        System.out.println("Livre recommandé !");
    }
}