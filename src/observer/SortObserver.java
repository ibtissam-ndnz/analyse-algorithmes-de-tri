package observer;

public interface SortObserver {

    public void startSort(int[] initialState);

    public void endSort(int[] finalState,
                     long times,
                     int nbComparisons,
                     int nbAccesses,
                     int nbAssignments);

    public void comparison(int x1, int x2);

    public void access(int x);

    public void assignment(int x, int newX);

    public void exchange(int x1, int x2);

}