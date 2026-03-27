package algos;

/**
 * Implémentation du tri à bulles.
 * Compare et échange les éléments adjacents de façon répétée.
 * S'arrête tôt si le tableau est déjà trié.
 *
 * @param <T> le type des éléments à trier, doit être comparable
 */
public class BubbleSort<T extends Comparable<T>> extends AbstractSort<T> {

    /**
     * Nom du tri.
     */
    @Override
    public String getName() {
        return "Tri à bulles";
    }

    /**
     * Trie le vecteur par la méthode du tri à bulles.
     * @param data le vecteur à trier
     */
    @Override
    protected void doSort(generateur.Vector<T> data) {
        int n = data.size();
        boolean change;

        for (int i = 0; i < n - 1; i++) {
            change = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (toCompare(data, j, j + 1) > 0) {
                    toExchange(data, j, j + 1);
                    change = true;
                }
            }

            if (!change) {
                break; //tableau déjà trié
            }
        }
    }
}
