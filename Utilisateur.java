package EX9;

import java.util.ArrayList;

public class Utilisateur {

    private int identifiant;
    private String nom;
    private ArrayList<Document> historique = new ArrayList<>();

    public Utilisateur(int id, String nom) {
        this.identifiant = id;
        this.nom = nom;
    }

    public void emprunterDocument(Document d) {
        d.emprunter();
        historique.add(d);
    }

    public void retournerDocument(Document d) {
        d.retourner();
    }

    public void afficherHistorique() {
        System.out.println("Historique de " + nom);
        for (Document d : historique) {
            System.out.println(d.titre);
        }
    }
}
