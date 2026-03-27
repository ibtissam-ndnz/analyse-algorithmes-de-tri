package algos;

/**
 * Implémentation du tri par insertion.
 * Insère chaque élément à sa position correcte dans la partie déjà triée.
 *
 * @param <T> le type des éléments à trier, doit être comparable
 */
public class InsertionSort<T extends Comparable<T>> extends AbstractSort<T> {

    /**
     * Nom du tri.
     */
    @Override
    public String getName() {
        return "Tri par insertion";
    }

    /**
     * Trie le vecteur par la méthode du tri par insertion.
     * @param data le vecteur à trier
     */
    @Override
    protected void doSort(generateur.Vector<T> data) {
        int n = data.size();

        for (int i = 1; i < n; i++) {
            T key = read(data, i);   // valeur à insérer
            int j = i - 1;

            // Décalage des éléments plus grands que key
            while (j >= 0 && compareValue(data, j, key) > 0) {
                write(data, j + 1, read(data, j));
                j--;
            }

            // Insertion de key à la bonne position
            write(data, j + 1, key);
        }
    }
}
