package algos;

public interface SortStrategy {

    /**
     * Trie le tableau donné en paramètre.
     *
     * @param donnees tableau d'entiers à sort
     */
    void sort(int[] data);

    /**
     * Donne le nom de la stratégie de tri 
     */
    String getName();
}
