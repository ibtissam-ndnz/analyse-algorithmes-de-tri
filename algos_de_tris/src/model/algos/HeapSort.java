package algos;

public class HeapSort<T extends Comparable<T>> extends AbstractSort<T> {

    @Override
    public String getName() {
        return "Tri par tas";
    }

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