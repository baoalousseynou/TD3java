package sn.albao.l2gl.app.model;
import sn.albao.l2gl.app.model.Affichable;

import java.util.Objects;

public class Module implements Affichable,Identifiable{
    private final String libelle;
    private final String code;

    public String getLibelle() {
        return libelle;
    }
    public String getCode() {
        return code;
    }


    public String afficher(){
        String id = "Nom : "+getCode()+"\nEmail : "+getLibelle();
        return id;
    }
    @Override
    public String identifiant() {
        return getCode();
    }

    public Module(String code, String libelle){
        this.code = code;
        this.libelle = libelle;
    }

    @Override
    public boolean equals (Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (getClass() != o.getClass()) return false;
        Module M = (Module) o;
        return Objects.equals(getCode(),M.getCode());
    }

    @Override
    public int hashCode() {
        return getCode().hashCode();
    }

    @Override
    public String toString() {
        return String.format("%s",getLibelle());
    }
}
