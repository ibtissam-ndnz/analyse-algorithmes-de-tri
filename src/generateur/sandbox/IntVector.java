package generateur;
import java.util.*;

public class IntVector<T extends Comparable<T>>{
    ArrayList<T> vector = new ArrayList<T>(10);
    
    //Constructeur - nope... Au lieu de ça on va utiliser le pattern factory
    public IntVector(int taille){
        this.vector = new ArrayList<T>(taille);
        for(int i=0; i<taille; i++){
            this.vector.add(Integer.valueOf(i));
        }   
        // if(T extends ){
        // }
    }


    // @Override
    // public void echanger(int i, int j) {
    //     Integer a = vector.get(i);
    //     Integer b = vector.get(j);
    //     Integer tmp = a;
    //     vector.set(i, b);
    //     vector.set(j, tmp);
    // }
    // @Override 
    // public Integer getElement(int position){
    //     return this.vector.get(position);
    // }
}
