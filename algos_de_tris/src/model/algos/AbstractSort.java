package algos;

import observer.*;
import java.util.*;

/**
 * Classe abstraite représentant un algorithme de tri générique.
 * @param <T> le type des éléments à trier, doit être comparable
**/
public abstract class AbstractSort<T extends Comparable<T>> implements SortStrategy<T> {

    //protected List<List<T>> states = new ArrayList<>(); //Enlevé pcq ca bouffe la RAM (le message de stockage plein qu'on avait)
    protected int nbComparisons = 0;
    protected int nbAccesses = 0;
    protected int nbAssignments = 0;

    private final List<SortObserver<T>> observers = new ArrayList<>();

    /**
     * Ajoute un observer au tri.
     *
     * @param observer l'observer à ajouter
     */
    public void addObserver(SortObserver<T> observer) {
        observers.add(observer);
    }

    /**
     * Retire un observer du tri.
     *
     * @param observer l'observer à retirer
     */
    public void retirerobserver(SortObserver<T> observer) {
        observers.remove(observer);
    }

    //final parce que les enfants ne peuvent pas la modifier. --final nope accepeted comme signature chez la classe mère
    /**
     * Lance le tri : remet les compteurs à zéro, mesure le temps d'exécution
     * et notifie les observers du début et de la fin.
     * @param data le vecteur à trier
     */
    @Override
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
    /**
     * Logique concrète du tri, à implémenter par les sous-classes.
     * @param vector le vecteur à trier
     */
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
     * Compare deux éléments du vecteur aux indices i et j.
     * @return négatif, zéro ou positif selon l'ordre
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
     * Compare l'élément à l'indice x à une valeur de référence.
     * @return négatif, zéro ou positif selon l'ordre
     */
    protected int compareValue(generateur.Vector<T> data, int x, T valeur) {
        nbComparisons++;
        nbAccesses++;
        notifyAccess(x);
        notifyComparison(x, -1);
        return data.comparerValeur(x, valeur);
    }

     /**
     * Lit l'élément à l'indice i.
     * @return l'élément en position i
     */
    protected T read(generateur.Vector<T> data, int i) {
        nbAccesses++;
        notifyAccess(i);
        return data.getElement(i);
    }

    /**
     * Écrit une valeur à l'indice i.
     */
    protected void write(generateur.Vector<T> data, int i, T valeur) {
        nbAssignments++;
        nbAccesses++;
        data.setElement(i, valeur);
        notifyAssignment(i, valeur);
    }

     /**
     * Échange les éléments aux indices i et j.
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
    /** Remet les compteurs de comparaisons, accès et assignations à zéro. */
    private void reset() {
        nbComparisons = 0;
        nbAccesses = 0;
        nbAssignments = 0;
        //states = new ArrayList<>();
    }

    /**
     * Notifie les observers du début du tri.
     * @param data état initial du vecteur
     */
    private void notifyBeginning(generateur.Vector<T> data) {
        for (SortObserver<T> o : observers) {
            o.startSort(data.clone()); // clone pour ne pas modifier le tableau d'origine (les bails de référence)
        }
    }

    /**
     * Notifie les observers de la fin du tri.
     * @param data  état final du vecteur
     * @param times temps d'exécution en millisecondes
     */
    private void notifyEnd(generateur.Vector<T> data, long times) {
        for (SortObserver<T> o : observers) {
            o.endSort(data.clone(), times,
                         nbComparisons, nbAccesses, nbAssignments);
        }
    }

    /**
     * Notifie les observers d'une comparaison entre les indices i et j.
     * @param i indice du premier élément
     * @param j indice du second élément
     */
    private void notifyComparison(int i, int j) {
        for (SortObserver<T> o : observers) {
            o.comparison(i, j);
        }
    }

    /**
     * Notifie les observers d'un accès à l'indice i.
     * @param i indice de l'élément accédé
     */
    private void notifyAccess(int i) {
        for (SortObserver<T> o : observers) {
            o.access(i);
        }
    }

    /**
     * Notifie les observers d'une assignation à l'indice i.
     * @param i      indice de l'élément modifié
     * @param valeur nouvelle valeur assignée
     */
    private void notifyAssignment(int i, T valeur) {
        for (SortObserver<T> o : observers) {
            o.assignment(i, valeur);
        }
    }

    /**
     * Notifie les observers d'un échange entre les indices i et j.
     * @param i indice du premier élément
     * @param j indice du second élément
     */
    private void notifyExchange(int i, int j) {
        for (SortObserver<T> o : observers) {
            o.exchange(i, j);
        }
    }

    /**
     * Sauvegarde un instantané de l'état actuel du vecteur.
     * @param data le vecteur dont l'état est à sauvegarder
     */
    protected void saveState(generateur.Vector<T> data) {
    List<T> snapshot = new ArrayList<>();
    for (int i = 0; i < data.size(); i++) {
        snapshot.add(data.getElement(i));
    }
}
    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }
}
