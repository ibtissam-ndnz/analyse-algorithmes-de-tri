package algos;

public class ShellSort<T extends Comparable<T>> extends AbstractSort<T> {

    @Override
    public String getName() {
        return "Tri de Shell";
    }

    @Override
    protected void doSort(generateur.Vector<T> data) {
        int n = data.size();

        // Séquence de Knuth : 1, 4, 13, 40, 121...
        int gap = 1;
        while (gap < n / 3)
            gap = gap * 3 + 1;

        // Insertion par gap décroissant
        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                T key = read(data, i);
                int j = i - gap;

                while (j >= 0 && compareValue(data, j, key) > 0) {
                    write(data, j + gap, read(data, j));
                    j -= gap;
                }
                write(data, j + gap, key);
            }
            gap /= 3;
        }
    }
}