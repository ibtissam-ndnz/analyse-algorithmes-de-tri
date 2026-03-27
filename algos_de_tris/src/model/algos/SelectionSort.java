package algos;

/**
 * Implémentation du tri par sélection.
 * Recherche le minimum dans la partie non triée et le place à sa position correcte.
 *
 * @param <T> le type des éléments à trier, doit être comparable
 */
public class SelectionSort<T extends Comparable<T>> extends AbstractSort<T> {

    /**
     * Nom du tri.
     */
    @Override
    public String getName() {
        return "Tri par sélection";
    }

    /**
     * Trie le vecteur par la méthode du tri par sélection.
     * @param data le vecteur à trier
     */
    @Override
    protected void doSort(generateur.Vector<T> data) {
        int n = data.size();

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // Recherche du minimum 
            for (int j = i + 1; j < n; j++) {
                if (toCompare(data, j, minIndex) < 0) {
                    minIndex = j;
                }
            }

            // Échange si nécessaire
            if (minIndex != i) {
                toExchange(data, i, minIndex);
            }
        }
    }
}
