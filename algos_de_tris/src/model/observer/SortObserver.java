package observer;

/**
 * Interface définissant le contrat d'un observer pour un algorithme de tri.
 *
 * @param <T> le type des éléments, doit être comparable
 */
public interface SortObserver <T extends Comparable<T>>{

    /**
     * Appelé au début du tri.
     * @param initialState état initial du vecteur
     */
    public void startSort(generateur.Vector<T> initialState);

    /**
     * Appelé à la fin du tri.
     * @param finalState    état final du vecteur
     * @param times         temps d'exécution en millisecondes
     * @param nbComparisons nombre de comparaisons effectuées
     * @param nbAccesses    nombre d'accès effectués
     * @param nbAssignments nombre d'assignations effectuées
     */
    public void endSort(generateur.Vector<T> finalState,
                     long times,
                     int nbComparisons,
                     int nbAccesses,
                     int nbAssignments);

    /**
     * Appelé lors d'une comparaison entre les indices x1 et x2.
     * @param x1 indice du premier élément
     * @param x2 indice du second élément, ou -1 si comparaison avec une valeur
     */
    public void comparison(int x1, int x2);

    /**
     * Appelé lors d'un accès à l'indice x.
     * @param x indice de l'élément accédé
     */
    public void access(int x);

    /**
     * Appelé lors d'une assignation à l'indice x.
     * @param x    indice de l'élément modifié
     * @param newX nouvelle valeur assignée
     */
    public void assignment(int x, T newX);

    /**
     * Appelé lors d'un échange entre les indices x1 et x2.
     * @param x1 indice du premier élément
     * @param x2 indice du second élément
     */
    public void exchange(int x1, int x2);

}