package algos;
/**  
 * Algorithme de tri rapide                                                                                                                                                        
 * @author AGBOHOUTO Jody-Ange                                                              
 */

public class QuickSort extends AbstractSort {

    @Override
    public String getName() {
        return "Tri Rapide";
    }

    @Override
    protected void doSort(int[] data) {
        quickSort(data, 0, data.length - 1);
    }

    private void quickSort(int[] data, int start, int end) {
        if (start < end) {
            int pivotPosition = xender(data, start, end);

            quickSort(data, start, pivotPosition - 1);
            quickSort(data, pivotPosition + 1, end);
        }
    }

    private int xender(int[] data, int start, int end) {
        // Dernier élément comme pivot
        int pivot = read(data, end);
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
