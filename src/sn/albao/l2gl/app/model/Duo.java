package sn.albao.l2gl.app.model;

import java.util.Objects;

public class Duo <A,B>{
    private A a;
    private B b;

    public A getA(){
        return a;
    }

    public B getB() {
        return b;
    }

    @Override
    public String toString() {
        return "";
    }

    public Duo (A a, B b){
        if (a == null || b == null){
            throw new IllegalArgumentException("Duo invalide!");
        }else{
            this.a = a;
            this.b = b;
            System.out.println(a);
            System.out.println(b);
        }
    }
    @Override
    public boolean equals (Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (getClass() != o.getClass()) return false;
        Duo D = (Duo) o;
        return (Objects.equals(getA(),D.getA()) && Objects.equals(getB(),D.getB()));
    }


}
