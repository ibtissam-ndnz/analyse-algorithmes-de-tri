package algos;

import observer.*;
import java.util.*;

public abstract class AbstractSort implements SortStrategy {

    protected int nbComparisons = 0;
    protected int nbAccesses = 0;
    protected int nbAssignments = 0;

    private final List<SortObserver> observers = new ArrayList<>();

    public void addObserver(SortObserver observer) {
        observers.add(observer);
    }

    public void retirerobserver(SortObserver observer) {
        observers.remove(observer);
    }

    @Override
    //final parce que les enfants ne peuvent pas la modifier.
    public final void sort(int[] data) {
        reset();
        notifyBeginning(data);

        long start = System.nanoTime();
        doSort(data); // méthode abstraite à implémenter par les enfants
        long end = System.nanoTime();

        notifyEnd(data, end - start);
    }

    //Méthode abstraite
    protected abstract void doSort(int[] data);

    //Getters
    public int getNbComparisons() { 
        return nbComparisons; 
    }
    public int getNbAccesses() { 
        return nbAccesses;
    }
    public int getNbAssignments() { 
        return nbAssignments; 
    }

    //Les méthodes pour que les enfants ne touchent plus au tableau, ils accedent directement grâce aux differentes methodes ci-dessous

    /**
     * Comparer deux cases du tableau et notifie les observers
     */
    protected int toCompare(int[] data, int i, int j) {
        nbAccesses += 2;
        nbComparisons++;
        notifyComparison(i, j);
        notifyAccess(i);
        notifyAccess(j);
        return Integer.compare(data[i], data[j]);
    }

    /**
     * Comparer une case du tableau à une valeur et notifie les observers
     */
    protected int compareValue(int[] data, int x, int valeur) {
        nbComparisons++;
        nbAccesses++;
        notifyAccess(x);
        notifyComparison(x, -1);
        return Integer.compare(data[x], valeur);
    }

    /**
     * Lire une case et notifie les observers
     */
    protected int read(int[] data, int i) {
        nbAccesses++;
        notifyAccess(i);
        return data[i];
    }

    /**
     * Écrire dans une case et notifie les observers
     */
    protected void write(int[] data, int i, int valeur) {
        nbAssignments++;
        nbAccesses++;
        data[i] = valeur;
        notifyAssignment(i, valeur);
    }

    /**
     * Échanger deux cases et notifie les observers
     */
    protected void toExchange(int[] data, int i, int j) {
        int tmp = read(data, i);
        write(data, i, read(data, j));
        write(data, j, tmp);
        notifyExchange(i, j);
    }

    //Methodes internes à la classe)

    private void reset() {
        nbComparisons = 0;
        nbAccesses = 0;
        nbAssignments = 0;
    }

    private void notifyBeginning(int[] data) {
        for (SortObserver o : observers) {
            o.startSort(data.clone()); // clone pour ne pas modifier le tableau d'origine
        }
    }

    private void notifyEnd(int[] data, long times) {
        for (SortObserver o : observers) {
            o.endSort(data.clone(), times,
                         nbComparisons, nbAccesses, nbAssignments);
        }
    }

    private void notifyComparison(int i, int j) {
        for (SortObserver o : observers) {
            o.comparison(i, j);
        }
    }

    private void notifyAccess(int i) {
        for (SortObserver o : observers) {
            o.access(i);
        }
    }

    private void notifyAssignment(int i, int valeur) {
        for (SortObserver o : observers) {
            o.assignment(i, valeur);
        }
    }

    private void notifyExchange(int i, int j) {
        for (SortObserver o : observers) {
            o.exchange(i, j);
        }
    }

    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
}
