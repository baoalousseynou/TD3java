package sn.albao.l2gl.app.model;

public class TableauxUtilils {
    public static <T> int indexOf(T[] tab, T cible){
        if(cible==null){
            return 0;
        }else {
            for(int i=0; i<tab.length; i++){
                if(tab[i].equals(cible)){
                    return i+1;
                }
            }
            return -1;
        }
    }
}
