package EX_1;

public class Etudiant extends Personne{
	String niveauEtude;
    double moyenne;
    
    public Etudiant(String nom, String prenom, int age, String niveauEtude, double moyenne) {
        super(nom, prenom, age);
        this.niveauEtude = niveauEtude;
        this.moyenne = moyenne;
    }
    
    public String calculerMention() {
    	if(moyenne>=16) return "Tres bien";
    	else if (moyenne>=14) return "bien";
    	else if (moyenne>=12) return "Assez bien";
    	else return "Ajourne";
    }
    
    public boolean estAdmis() {
    	return moyenne>=12;
    }
    
    public void afficherProfil() {
    	afficherInformations();
        System.out.println("Niveau : " + niveauEtude);
        System.out.println("Moyenne : " + moyenne);
        System.out.println("Mention : " + calculerMention());
        System.out.println("Admis : " + (estAdmis() ? "Oui" : "Non"));
    }
    
}

