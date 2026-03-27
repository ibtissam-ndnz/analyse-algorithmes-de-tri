package algos;

/**
 * Implémentation du tri fusion (merge sort).
 * Divise récursivement le vecteur en deux moitiés, les trie puis les fusionne.
 *
 * @param <T> le type des éléments à trier, doit être comparable
 */
public class MergeSort<T extends Comparable<T>> extends AbstractSort<T> {

    /**
     * Nom du tri.
     */
    @Override
    public String getName() {
        return "Tri fusion";
    }

    /**
     * Trie le vecteur par la méthode du tri fusion.
     * @param data le vecteur à trier
     */
    @Override
    protected void doSort(generateur.Vector<T> data) {
        mergeSort(data, 0, data.size() - 1);
    }

    /**
     * Divise récursivement le vecteur entre les indices gauche et droite.
     * @param data   le vecteur à trier
     * @param gauche indice de début
     * @param droite indice de fin
     */
    private void mergeSort(generateur.Vector<T> data, int gauche, int droite) {
        if (gauche >= droite) return;

        int milieu = (gauche + droite) / 2;
        mergeSort(data, gauche, milieu);
        mergeSort(data, milieu + 1, droite);
        fusionner(data, gauche, milieu, droite);
    }

    /**
     * Fusionne deux sous-tableaux adjacents en un seul tableau trié.
     * @param data   le vecteur
     * @param gauche indice de début du premier sous-tableau
     * @param milieu indice de fin du premier sous-tableau
     * @param droite indice de fin du second sous-tableau
     */
    private void fusionner(generateur.Vector<T> data, int gauche, int milieu, int droite) {
        int tailleGauche = milieu - gauche + 1;
        int tailleDroite = droite - milieu;

        // Copie des deux moitiés
        @SuppressWarnings("unchecked")
        T[] partieGauche = (T[]) new Comparable[tailleGauche];
        @SuppressWarnings("unchecked")
        T[] partieDroite = (T[]) new Comparable[tailleDroite];

        for (int i = 0; i < tailleGauche; i++)
            partieGauche[i] = read(data, gauche + i);
        for (int j = 0; j < tailleDroite; j++)
            partieDroite[j] = read(data, milieu + 1 + j);

        // Fusion
        int i = 0, j = 0, k = gauche;
        while (i < tailleGauche && j < tailleDroite) {
            if (partieGauche[i].compareTo(partieDroite[j]) <= 0) {
                write(data, k, partieGauche[i]);
                i++;
            } else {
                write(data, k, partieDroite[j]);
                j++;
            }
            nbComparisons++;
            k++;
        }
        while (i < tailleGauche) { write(data, k++, partieGauche[i++]); }
        while (j < tailleDroite) { write(data, k++, partieDroite[j++]); }
    }
}