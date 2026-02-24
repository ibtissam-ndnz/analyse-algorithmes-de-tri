package observer;

import generateur.Vector;
import java.io.FileWriter;
import java.io.IOException;

public class CsvMetricsObserver<T extends Comparable<T>> implements SortObserver<T> {

    private final String filePath;
    private final String algorithm; 
    private int dataSize = 0;

    public CsvMetricsObserver(String filePath, String algorithm) {
        this.filePath = filePath;
        this.algorithm = algorithm;
    }

    @Override
    public void startSort(Vector<T> initialState) {
        dataSize = initialState.size();
    }

    @Override
    public void endSort(Vector<T> finalState,
                        long time,
                        int nbComparisons,
                        int nbAccesses,
                        int nbAssignments) {
        //True pour que ça ne supprime pas ce qu'il y avait dans le fichier csv...
        //Réfléchir à vider le .csv à chaque nouvelle exécution de la démo ou à chaque nouvelle analyse
        //Peut être jouer sur le nom de l'algo de tri pour que si c'est le premier alors ça vide le csv
        //On y est presque guys ;)
        try (FileWriter fw = new FileWriter(filePath, true)) {
            fw.write(algorithm + "," +
                     dataSize + "," +
                     time + "," +
                     nbComparisons + "," +
                     nbAccesses + "," +
                     nbAssignments + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override public void comparison(int x1, int x2) {}
    @Override public void access(int x) {}
    @Override public void assignment(int x, T newX) {}
    @Override public void exchange(int x1, int x2) {}
}