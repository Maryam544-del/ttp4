package EX9;

abstract class Document {
     int identifiant;
     String titre;
     String auteur;
     boolean disponible;

    public Document(int id, String titre, String auteur) {
        this.identifiant = id;
        this.titre = titre;
        this.auteur = auteur;
        this.disponible = true;
    }

    public void emprunter() {
        if (disponible) {
            disponible = false;
            System.out.println(titre + " emprunté.");
        } else {
            System.out.println(titre + " n'est pas disponible.");
        }
    }

    public void retourner() {
        disponible = true;
        System.out.println(titre + " retourné.");
    }

    public void afficherInformations() {
        System.out.println("ID: " + identifiant + ", Titre: " + titre + ", Auteur: " + auteur + ", Disponible: " + disponible);
    }

    public abstract int calculerDureeEmpruntMax();
}