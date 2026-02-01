package generateur;
import java.util.*;

public class IntVector implements Vector<Integer>{
    ArrayList<Integer> vector = new ArrayList<Integer>(10);
    
    //Constructeur 
    public IntVector(int taille){
        this.vector = new ArrayList<Integer>(taille);
        for(int i=0; i<taille; i++){
            this.vector.add(Integer.valueOf(i));
        }
    }


    @Override
    public void echanger(int i, int j) {
        Integer a = vector.get(i);
        Integer b = vector.get(j);
        Integer tmp = a;
        vector.set(i, b);
        vector.set(j, tmp);
    }
    @Override 
    public Integer getElement(int position){
        return this.vector.get(position);
    }
}
