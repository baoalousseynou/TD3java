package sn.albao.l2gl.app.model;


import java.util.Objects;

public class Note {
    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    public Note(Etudiant etudiant, Module module, double valeur){
        if (valeur>20 || valeur<0){
            throw new IllegalArgumentException("note invalide!");
        }else {
            this.valeur = valeur;
            this.etudiant = etudiant;
            this.module = module;
        }
    }
    public boolean estValidee(){
        if (getValeur()>=10){
            return true;
        }else
            return false;
    }
    public String mention (){
        if (getValeur() < 10) return etudiant.getNom()+" : Ajourné";
        else if (getValeur() < 12) return etudiant.getNom()+" : Passable";
        else if (getValeur() < 14) return etudiant.getNom()+" : Assez bien";
        else if (getValeur() < 16) return etudiant.getNom()+" : Bien";
        else return etudiant.getNom()+" : Très bien";
    }

    @Override
    public boolean equals (Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (getClass() != o.getClass()) return false;
        Note N = (Note) o;
        return (Objects.equals(etudiant, N.etudiant) && Objects.equals(module,N.module));
    }

    @Override
    public int hashCode() {
        return etudiant.getMatricule().hashCode() + module.getCode().hashCode();
    }

    @Override
    public String toString() {
        String e = etudiant.toString();
        String m = module.toString();
        return String.format("Note : %2.f\n %s\n %s",getValeur(),e,m);
    }
}
