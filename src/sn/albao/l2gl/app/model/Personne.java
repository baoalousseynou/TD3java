package sn.albao.l2gl.app.model;

import javax.management.relation.Role;

abstract public class Personne {
    private final String nom;
    private final  String email;

    public String getEmail() {
        return email;
    }
    public String getNom() {
        return nom;
    }


    public abstract String role();

    public String identite(){
        String id = "Nom : "+getNom()+"\nEmail : "+getEmail();
        return id;
    }



    public Personne(String nom,String email){
        if (nom.isBlank() || email.isBlank()){
            throw new IllegalArgumentException("Champs vide!");
        }else if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")){
            this.nom = nom;
            this.email = email;
        }else
            throw new IllegalArgumentException("Email invalid!");
    }

    public final String carte(){
        String id = identite();
        String role = role();

        return (id + role);
    }



}
