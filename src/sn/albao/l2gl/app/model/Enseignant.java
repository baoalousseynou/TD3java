package sn.albao.l2gl.app.model;

public class Enseignant extends Personne {

    private final String numeroSomme;


    public Enseignant(String nom, String email,String numeroSomme) {
        super(nom, email);
        this.numeroSomme = numeroSomme;
    }

    public String getNumeroSomme() {
        return numeroSomme;
    }

    @Override
    public String role() {
        return "\nRôle : Enseigant";
    }

    @Override
    public String identite() {
        return super.identite() + "\nSomme : "+getNumeroSomme();
    }

    @Override
    public String toString() {
        return String.format("Nom : %s \nEmail : %s\nNuméroSomme : %s",getNom(),getEmail(),getNumeroSomme());
    }
}
