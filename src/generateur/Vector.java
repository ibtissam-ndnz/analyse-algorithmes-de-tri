package generateur;

public interface Vector<T extends Comparable<T>> {
    //Taille ?
    int size();
    public T getElement(int position);
    void setElement(int i, T value);
    public boolean comparerElements(int i, int j);
    public void echangerElements(int i, int j);
    // ???? Méthode pour afficher le vecteur, pour test ou vérif
    //public Vector<T> vecteurDeBase(int taille); ??? Avoir le truc de base por la comparaison à la base triée
    //...
}


//Petite idée qui m'est venue : histoire de pas oublier je squate ici :)
//Pour évaluer le taux de désordre, plutot considérer le nb d'élement à son bon emplacement en partant de la base du mm tb en versionn triée
//Exemple en partant de la base triée [0,1,2,3,4,5,6,7,8,9]
//[5,1,8,3,9,2,6,7,4,0] 1,3,6,7 sont aux bonnes positions soit 4/10 soit un taux de désordre de 0.6 ou 60%
//Piste à creuser
//