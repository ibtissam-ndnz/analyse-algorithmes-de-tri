package generateur;

public interface Vector<T extends Comparable<T>> {
    public int size();
    public T getElement(int position);
    public void setElement(int i, T value);
    public void echangerElements(int i, int j);
    public int comparerElements(int i, int j);
    public int comparerValeur(int pos, T valeur);
    public Vector<T> clone();
    // Méthode pour afficher le vecteur, pour test ou vérif
    public String afficherVecteur();
    //... 
}