package observer;

public interface SortObserver <T extends Comparable<T>>{

    public void startSort(generateur.Vector<T> initialState);

    public void endSort(generateur.Vector<T> finalState,
                     long times,
                     int nbComparisons,
                     int nbAccesses,
                     int nbAssignments);

    public void comparison(int x1, int x2);

    public void access(int x);

    public void assignment(int x, T newX);

    public void exchange(int x1, int x2);

}