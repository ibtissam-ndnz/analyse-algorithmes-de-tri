package algos;

public class BubbleSort<T extends Comparable<T>> extends AbstractSort<T> {

    @Override
    public String getName() {
        return "Tri à bulles";
    }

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
