package algos;

/**
 * Implémentation du tri par tas (heap sort).
 * Construit un max-heap puis extrait les éléments un par un.
 *
 * @param <T> le type des éléments à trier, doit être comparable
 */
public class HeapSort<T extends Comparable<T>> extends AbstractSort<T> {

    /**
     * Nom du tri.
     */
    @Override
    public String getName() {
        return "Tri par tas";
    }

     /**
     * Trie le vecteur par la méthode du tri par tas.
     * @param data le vecteur à trier
     */
    @Override
    protected void doSort(generateur.Vector<T> data) {
        int n = data.size();

        // Construction du tas (max-heap)
        for (int i = n / 2 - 1; i >= 0; i--)
            entasser(data, n, i);

        // Extraction du max un par un
        for (int i = n - 1; i > 0; i--) {
            toExchange(data, 0, i);
            entasser(data, i, 0);
        }
    }

     /**
     * Maintient la propriété du tas à partir de la racine donnée.
     * @param data   le vecteur
     * @param n      taille de la portion du tas à considérer
     * @param racine indice de la racine du sous-arbre à entasser
     */
    private void entasser(generateur.Vector<T> data, int n, int racine) {
        int max    = racine;
        int gauche = 2 * racine + 1;
        int droite = 2 * racine + 2;

        if (gauche < n && toCompare(data, gauche, max) > 0)
            max = gauche;
        if (droite < n && toCompare(data, droite, max) > 0)
            max = droite;

        if (max != racine) {
            toExchange(data, racine, max);
            entasser(data, n, max);
        }
    }
}