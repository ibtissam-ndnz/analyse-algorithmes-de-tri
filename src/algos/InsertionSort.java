package algos;

public class InsertionSort extends AbstractSort {

    @Override
    public String getName() {
        return "Tri par insertion";
    }

    @Override
    protected void doSort(int[] data) {
        int n = data.length;

        for (int i = 1; i < n; i++) {
            int key = read(data, i);   // valeur à insérer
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
