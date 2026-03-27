package generateur;

/**
 * Interface définissant le contrat d'un vecteur de données.
 *
 * @param <T> le type des éléments, doit être comparable
 */
public interface Vector<T extends Comparable<T>> {

    /** @return la taille du vecteur */
    public int size();

     /**
     * Retourne l'élément à la position donnée.
     * @param position indice de l'élément
     * @return l'élément à la position donnée
     */
    public T getElement(int position);

    /**
     * Écrit une valeur à l'indice i.
     * @param i     indice de l'élément
     * @param value la valeur à écrire
     */
    public void setElement(int i, T value);

    /**
     * Échange les éléments aux indices i et j.
     * @param i indice du premier élément
     * @param j indice du second élément
     */
    public void echangerElements(int i, int j);

    /**
     * Compare les éléments aux indices i et j.
     * @return négatif, zéro ou positif selon l'ordre
     */
    public int comparerElements(int i, int j);

    /**
     * Compare l'élément à l'indice pos à une valeur de référence.
     * @return négatif, zéro ou positif selon l'ordre
     */
    public int comparerValeur(int pos, T valeur);

    /**
     * Retourne une copie indépendante du vecteur.
     * @return le clone du vecteur
     */
    public Vector<T> clone();

    // Méthode pour afficher le vecteur, pour test ou vérif
     /**
     * Retourne une représentation textuelle du vecteur.
     * @return le vecteur sous forme de chaîne
     */
    public String afficherVecteur();
    //... 
}