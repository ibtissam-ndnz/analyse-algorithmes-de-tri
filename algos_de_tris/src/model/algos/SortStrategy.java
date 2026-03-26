package algos;
import generateur.*;

public interface SortStrategy<T extends Comparable<T>> {
    public void sort(Vector<T> vector);
    String getName();
}
