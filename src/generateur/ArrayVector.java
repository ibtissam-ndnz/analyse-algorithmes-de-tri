package generateur;
import java.util.*;

public class ArrayVector<T extends Comparable<T>> implements Vector<T> {

    private ArrayList<T> data;

    public ArrayVector(ArrayList<T> data) {
        this.data = data;
    }

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public T getElement(int i) {
        return data.get(i);
    }

    @Override
    public void setElement(int i, T value) {
        data.set(i, value);
    }

    @Override
    public void echangerElements(int i, int j) {
        T tmp = data.get(i);
        data.set(i, data.get(j));
        data.set(j, tmp);
    }

    @Override
    public boolean comparerElements(int i, int j) {
        // !!!!!!!!! à gérer : lees comparaisons
        //return getElement(i).compareTo(getElement(j));
        return true;
    }
}