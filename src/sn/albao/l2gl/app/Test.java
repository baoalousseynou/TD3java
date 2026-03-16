package sn.albao.l2gl.app;

import sn.albao.l2gl.app.model.*;
import sn.albao.l2gl.app.model.Module;

import static sn.albao.l2gl.app.model.TableauxUtilils.indexOf;

public class Test {
    public static void main(String[] args){

        Personne p = new Etudiant("Al Ousseynou Bao","bao@gmail.com","2025-001");
        Etudiant p2 = new Etudiant("Mansour Mbacké Sow","massambaWalo@gmail.com","2025-003");
        Etudiant p3 = new Etudiant("Papa Amadou Kane","Kane@gmail.com","2025-002");
        Etudiant p4 = new Etudiant("Bamba Goumbala","goumbala@gmail.com","2025-005");
        System.out.println(p.identite());

        Affichable[] elements = new Affichable[4];
        elements[0] = p3;
        elements[1] = p2;
        elements[2] = new Module("Math","Mathématique");
        elements[3] = new Module("Algo","Algorithme");

        for (int i=0;i<elements.length;i++){
            System.out.println(elements[i].afficher());
        }

        Note n1 = new Note(p2,new Module("Math","Mathématique"),15);
        Note n2 = new Note(p3,new Module("Math","Mathématique"),18);
        Note n3 = new Note(p4,new Module("Math","Mathématique"),9);
        //System.out.println(n1.estValidee());
        System.out.println(n1.mention());
        //System.out.println(n2.estValidee());
        System.out.println(n2.mention());
        //System.out.println(n3.estValidee());
        System.out.println(n3.mention());


        if (p3.equals(p4)){
            System.out.println(p2.carte());
            System.out.println(p3.carte());
        }
        System.out.println(p4);

        Duo D = new Duo(p2,"mansour");
        Duo D2 = new Duo(p2,"mansour");
        if (D.equals(D2)){
            System.out.println("ya bien");
        }


        String[] tabString ={"Mansour","Fatou","Kane","Goumbal"};
        System.out.println(indexOf(tabString,"Fatou"));


        Module[] tabModule = {new Module("Math","Mathématique"),new Module("Algo","Algorithme"),new Module("Java","java")};
        System.out.println(indexOf(tabModule,null));

        Etudiant[] tabEtu = {p2,p3,p4};
        System.out.println(indexOf(tabEtu,new Etudiant("fatou","fatouch@gml.cm","2026-444")));

        Registre<Etudiant> REtu = new Registre<>(2);
        REtu.ajouter(p2);
        REtu.ajouter(p3);
        REtu.ajouter(p4);

        Registre<Module> RMod = new Registre<>(2);
        RMod.ajouter(new Module("Math","Mathématique"));
        RMod.ajouter(new Module("Math","Mathématique"));


    }
}
