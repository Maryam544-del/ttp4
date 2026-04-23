package EX_1;

public class Main {
    public static void main(String[] args) {

        Personne p = new Personne("najih", "sara", 20);
        System.out.println(p.estPresenter());
        System.out.println("Majeur ? " + p.estMajeur());

        System.out.println("-------------------");

        Etudiant e = new Etudiant("Moutrid", "Maryam", 20, "ID1", 11);
        System.out.println(e.estPresenter());
        System.out.println("Majeur ? " + e.estMajeur());

        System.out.println("\n--- Profil étudiant ---");
        e.afficherProfil();
    }
}
