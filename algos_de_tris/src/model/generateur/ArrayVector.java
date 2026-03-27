package generateur;
import java.util.*;

/**
 * Implémentation de {@link Vector} basée sur un {@link ArrayList}.
 * Supporte le clonage profond du vecteur.
 *
 * @param <T> le type des éléments, doit être comparable
 */
public class ArrayVector<T extends Comparable<T>> implements Vector<T>, Cloneable { //Cloneable car besoin pour pouvoir cloner (m"thode clone pour que des modifs ne soient pas sur les références d'origine)

    private ArrayList<T> data;

    /**
     * Construit un vecteur à partir d'une liste existante.
     * @param data la liste de données
     */
    public ArrayVector(ArrayList<T> data) {
        this.data = data;
    }

    @Override
    public String afficherVecteur() {
        String resultat = "";
        for (T element : data) {
            resultat += element.toString() + " ";
        }
        return resultat;
    }

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public T getElement(int i) {
        return data.get(i);
    }

    @Override
    public void setElement(int i, T value) {
        data.set(i, value);
    }

    @Override
    public void echangerElements(int i, int j) {
        T tmp = data.get(i);
        data.set(i, data.get(j));
        data.set(j, tmp);
    }

    @Override
    public int comparerElements(int i, int j) {
        return getElement(i).compareTo(getElement(j));
    }

    @Override
    public int comparerValeur(int pos, T val) {
        return getElement(pos).compareTo(val);
    }


    @SuppressWarnings("unchecked")  // Supprimer l'avertissement "Unchecked cast" ? besoin ou pzas ?
    
    /**
     * Retourne une copie profonde du vecteur.
     * @return le clone du vecteur
     */
    @Override
    public Vector<T> clone() {
        try {
            // Clonage superficiel de l'objet ArrayVector
            ArrayVector<T> clonedVector = (ArrayVector<T>) super.clone();
            
            // Clonage profond des éléments dans 'data' : crée une nouvelle liste
            clonedVector.data = new ArrayList<>(data.size());
            
            // Clonage des éléments un par un
            for (T element : data) {
                // Si T est Cloneable, tu peux l'appeler ici pour un clonage profond
                clonedVector.data.add(cloneElement(element)); 
            }
            
            return clonedVector;
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Méthode utilitaire pour cloner un élément de type T
    @SuppressWarnings("unchecked")
    /**
     * Clone un élément de type T si celui-ci implémente {@link Cloneable}.
     * Retourne l'élément tel quel sinon.
     * @param element l'élément à cloner
     * @return le clone de l'élément ou l'élément original
     */
    private T cloneElement(T element) {
        // Si l'élément est Cloneable, on le clone
        if (element instanceof Cloneable) {
            try {
                // On peut essayer d'invoquer la méthode "clone" sur l'élément
                return (T) element.getClass().getMethod("clone").invoke(element);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return element; // Retourne l'élément tel quel si il n'est pas Cloneable
    }




}