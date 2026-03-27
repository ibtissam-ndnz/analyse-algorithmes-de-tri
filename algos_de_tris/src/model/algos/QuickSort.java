package algos;

/**
 * Implémentation du tri rapide (quick sort).
 * Choisit un pivot et partitionne récursivement le vecteur autour de celui-ci.
 *
 * @param <T> le type des éléments à trier, doit être comparable
 */
public class QuickSort<T extends Comparable<T>> extends AbstractSort<T> {

    /**
     * Nom du tri.
     */
    @Override
    public String getName() {
        return "Tri Rapide";
    }

    /**
     * Trie le vecteur par la méthode du tri rapide.
     * @param data le vecteur à trier
     */
    @Override
    protected void doSort(generateur.Vector<T> data) {
        quickSort(data, 0, data.size() - 1);
    }

    /**
     * Trie récursivement le vecteur entre les indices start et end.
     * @param data  le vecteur
     * @param start indice de début
     * @param end   indice de fin
     */
    private void quickSort(generateur.Vector<T> data, int start, int end) {
        if (start < end) {
            int pivotPosition = xender(data, start, end);

            quickSort(data, start, pivotPosition - 1);
            quickSort(data, pivotPosition + 1, end);
        }
    }

     /**
     * Partitionne le vecteur autour du dernier élément comme pivot.
     * @param data  le vecteur
     * @param start indice de début
     * @param end   indice de fin (pivot)
     * @return l'indice final du pivot après partitionnement
     */
    private int xender(generateur.Vector<T> data, int start, int end) {
        // Dernier élément comme pivot
        T pivot = read(data, end);
        int i = start - 1;

        for (int j = start; j < end; j++) {
            if (compareValue(data, j, pivot) <= 0) {
                i++;
                toExchange(data, i, j);
            }
        }

        toExchange(data, i + 1, end);
        return i + 1;
    }

}
