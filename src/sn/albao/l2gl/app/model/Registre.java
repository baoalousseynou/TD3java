package sn.albao.l2gl.app.model;

public class Registre <T extends Identifiable> {
    private final T[] elments;
    private int taille;

    public Registre(int taille){
        elments =(T[]) new Identifiable[taille];
        this.taille = taille;
    }

    public void ajouter(T e){
        if (e==null) {
            System.out.println("Ajout impossible element nul.");
            return;
        } else if (taille() >= taille) {
            System.out.println("Ajout impossible tableau plein");
            return;
        }
        else {
            for (int i= 0; i<taille();i++){
                if (elments[i].identifiant().equals(e.identifiant())){
                    System.out.println("element déja ajouté");
                    return;
                }
            }
            elments[taille()] = e;
        }
    }

    public T rechercheParId( String id){
        for (T item : elments){
            if(item.identifiant() == id){
                return item;
            }
        }
        return  null;
    }

    public int taille(){
        int i=0;
        for (T e : elments){
            if (e!=null){
                i++;
            }
        }
        return i;
    }
}
