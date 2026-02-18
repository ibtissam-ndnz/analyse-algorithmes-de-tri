package algos;
/**  
 * Algorithme de tri rapide                                                                                                                                                        
 * @author AGBOHOUTO Jody-Ange                                                              
 */

public class QuickSort<T extends Comparable<T>> extends AbstractSort<T> {

    @Override
    public String getName() {
        return "Tri Rapide";
    }

    @Override
    protected void doSort(generateur.Vector<T> data) {
        quickSort(data, 0, data.size() - 1);
    }

    private void quickSort(generateur.Vector<T> data, int start, int end) {
        if (start < end) {
            int pivotPosition = xender(data, start, end);

            quickSort(data, start, pivotPosition - 1);
            quickSort(data, pivotPosition + 1, end);
        }
    }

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
