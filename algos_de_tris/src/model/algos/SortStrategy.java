package algos;
import generateur.*;

/**
 * Interface définissant le contrat d'un algorithme de tri.
 *
 * @param <T> le type des éléments à trier, doit être comparable
 */
public interface SortStrategy<T extends Comparable<T>> {
    /**
     * Trie le vecteur donné.
     * @param vector le vecteur à trier
     */
    public void sort(Vector<T> vector);
    
    /**
     * Retourne le nom de l'algorithme de tri.
     * @return le nom de l'algorithme
     */
    String getName();
}
