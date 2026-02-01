package generateur;

public interface Vector<T> {
    public abstract void echanger(int i, int j);
    public abstract T getElement(int position);
    //public abstract Vector<T> vecteurDeBase(int taille);
    //...
}
