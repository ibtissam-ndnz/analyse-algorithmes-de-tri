package algos;

public class SelectionSort<T extends Comparable<T>> extends AbstractSort<T> {

    @Override
    public String getName() {
        return "Tri par sélection";
    }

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
