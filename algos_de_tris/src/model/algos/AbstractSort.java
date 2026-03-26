package algos;

import observer.*;
import java.util.*;

public abstract class AbstractSort<T extends Comparable<T>> implements SortStrategy<T> {

    //protected List<List<T>> states = new ArrayList<>(); //Enlevé pcq ca bouffe la RAM (le message de stockage plein qu'on avait)
    protected int nbComparisons = 0;
    protected int nbAccesses = 0;
    protected int nbAssignments = 0;

    private final List<SortObserver<T>> observers = new ArrayList<>();

    public void addObserver(SortObserver<T> observer) {
        observers.add(observer);
    }

    public void retirerobserver(SortObserver<T> observer) {
        observers.remove(observer);
    }

    @Override
    //final parce que les enfants ne peuvent pas la modifier. --final nope accepeted comme signature chez la classe mère
    public void sort(generateur.Vector<T> data) {
        reset();
        notifyBeginning(data);

        long start = System.nanoTime();
        doSort(data); // méthode abstraite à implémenter par les enfants
        long end = System.nanoTime();

        long timeMs = (end - start) / 1_000_000;  // en millisecondes
        notifyEnd(data, timeMs);
    }
    

    //Méthode abstraite
    protected abstract void doSort(generateur.Vector<T> vector);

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
    protected int toCompare(generateur.Vector<T> data, int i, int j) {
        nbAccesses += 2;
        nbComparisons++;

        int result = data.comparerElements(i, j);//state
        //saveState(data);//state
        
        notifyComparison(i, j);
        notifyAccess(i);
        notifyAccess(j);
        return data.comparerElements(i, j);
    }

    /**
     * Comparer une case du tableau à une valeur et notifie les observers
     */
    protected int compareValue(generateur.Vector<T> data, int x, T valeur) {
        nbComparisons++;
        nbAccesses++;
        notifyAccess(x);
        notifyComparison(x, -1);
        return data.comparerValeur(x, valeur);
    }

    /**
     * Lire une case et notifie les observers
     */
    protected T read(generateur.Vector<T> data, int i) {
        nbAccesses++;
        notifyAccess(i);
        return data.getElement(i);
    }

    /**
     * Écrire dans une case et notifie les observers
     */
    protected void write(generateur.Vector<T> data, int i, T valeur) {
        nbAssignments++;
        nbAccesses++;
        data.setElement(i, valeur);
        notifyAssignment(i, valeur);
    }

    /**
     * Échanger deux cases et notifie les observers
     */
    protected void toExchange(generateur.Vector<T> data, int i, int j) {
        T tmp = read(data, i);
        write(data, i, read(data, j));
        write(data, j, tmp);
        notifyExchange(i, j);
        //Sauvegarder l'état pour JSON
        /**for (SortObserver<T> o : observers) {
            if (o instanceof JsonStateObserver) {
                ((JsonStateObserver<T>) o).saveState(data);
            }
        }**/
    }

    //Methodes internes à la classe

    private void reset() {
        nbComparisons = 0;
        nbAccesses = 0;
        nbAssignments = 0;
        //states = new ArrayList<>();
    }

    private void notifyBeginning(generateur.Vector<T> data) {
        for (SortObserver<T> o : observers) {
            o.startSort(data.clone()); // clone pour ne pas modifier le tableau d'origine (les bails de référence)
        }
    }

    private void notifyEnd(generateur.Vector<T> data, long times) {
        for (SortObserver<T> o : observers) {
            o.endSort(data.clone(), times,
                         nbComparisons, nbAccesses, nbAssignments);
        }
    }

    private void notifyComparison(int i, int j) {
        for (SortObserver<T> o : observers) {
            o.comparison(i, j);
        }
    }

    private void notifyAccess(int i) {
        for (SortObserver<T> o : observers) {
            o.access(i);
        }
    }

    private void notifyAssignment(int i, T valeur) {
        for (SortObserver<T> o : observers) {
            o.assignment(i, valeur);
        }
    }

    private void notifyExchange(int i, int j) {
        for (SortObserver<T> o : observers) {
            o.exchange(i, j);
        }
    }

    protected void saveState(generateur.Vector<T> data) {
    List<T> snapshot = new ArrayList<>();
    for (int i = 0; i < data.size(); i++) {
        snapshot.add(data.getElement(i));
    }
    //states.add(snapshot);
}
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
    // public List<List<T>> getStates() {
    //     return states;
    // }
}
