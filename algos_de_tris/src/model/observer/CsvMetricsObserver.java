package observer;

import generateur.Vector;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Observer enregistrant les métriques du tri dans un fichier CSV.
 * Crée le fichier avec un en-tête si celui-ci n'existe pas encore.
 *
 * @param <T> le type des éléments, doit être comparable
 */
public class CsvMetricsObserver<T extends Comparable<T>> implements SortObserver<T> {

    private final String filePath;
    private final String algorithm;
    private double tauxDesordre;
    private double pivot;
    private double spread;
    private final int taille;

    /**
     * Construit un observer CSV avec les paramètres du tri.
     * @param filePath     chemin du fichier CSV
     * @param algorithm    nom de l'algorithme
     * @param taille       taille du vecteur
     * @param tauxDesordre taux de désordre appliqué
     * @param pivot        position centrale de la zone de désordre
     * @param spread       étendue de la zone de désordre
     */
    public CsvMetricsObserver(String filePath, String algorithm,int taille,
                               double tauxDesordre, double pivot, double spread) {
        this.filePath = filePath;
        this.algorithm = algorithm;
        this.tauxDesordre = tauxDesordre;
        this.pivot = pivot;
        this.spread = spread;
        this.taille = taille;
    }
    
    @Override
    public void startSort(Vector<T> initialState) {
    }

    @Override
    public void endSort(Vector<T> finalState,
                        long time,
                        int nbComparisons,
                        int nbAccesses,
                        int nbAssignments) {

        // On crée un objet File pour manipuler le chemin
        File file = new File(filePath);
        // Vérifie si le csv est vide ou pas ou si carrememnt il n'existe pas
        boolean isNewFile = !file.exists() || file.length() == 0;

        try (FileWriter fw = new FileWriter(filePath, true)) {
            if (isNewFile) {
                fw.write("Algorithme,Taille,Taux_desordre,Pivot,Ecart,Temps_execution(ms),Comparaisons,Access,Assignations\n");
            }
            fw.write(algorithm + "," +
                     taille + "," +
                     tauxDesordre + "," +
                     pivot + "," +
                     spread + "," +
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
