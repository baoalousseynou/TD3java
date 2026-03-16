package sn.albao.l2gl.app.model;
import sn.albao.l2gl.app.model.Identifiable;
import java.util.Objects;

public final class Etudiant extends Personne implements Affichable,Identifiable {
    private final String matricule ;

    public String getMatricule() {
        return matricule;
    }


    public String role(){
        return "\nRôle = Etudiant";
    }
    public String identite(String matricule){
        String id = super.identite()+"\nMatricule : "+matricule;
        return id;
    }
    @Override
    public String afficher(){
        String id = "Nom : "+getNom()+"\nEmail : "+getEmail();
        return id;
    }

    @Override
    public String identifiant() {
        return getMatricule();
    }

    public Etudiant (String nom, String email, String matricule ){
        if (matricule.matches("^\\d{4}-\\d{3}$")){
            this.matricule = matricule;
        }else
            throw new IllegalArgumentException("Matricule invalide");
        super(nom,email);
    }


    @Override
    public boolean equals (Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (getClass() != o.getClass()) return false;
        Etudiant E = (Etudiant) o;
        return Objects.equals(getMatricule(),E.getMatricule());
    }

    @Override
    public int hashCode() {
        return getMatricule().hashCode();
    }

    @Override
    public String toString (){
        return String.format("Matricule : %s \nNom : %s \nEmail : %s",getMatricule(),getNom(),getEmail());
    }
}
