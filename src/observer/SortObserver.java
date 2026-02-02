package observer;

public interface SortObserver {

    void startSort(int[] initialState);

    void endSort(int[] finalState,
                     long times,
                     int nbComparisons,
                     int nbAccesses,
                     int nbAssignments);

    void comparison(int x1, int x2);

    void access(int x);

    void assignment(int x, int newX);

    void exchange(int x1, int x2);

}