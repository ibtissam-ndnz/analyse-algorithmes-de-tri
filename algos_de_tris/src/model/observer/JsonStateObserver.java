package observer;

import generateur.Vector;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Observer enregistrant les événements du tri dans un fichier JSON.
 * @param <T> le type des éléments, doit être comparable
 */
public class JsonStateObserver<T extends Comparable<T>> implements SortObserver<T> {

    private final String filePath;
    private final String algoName;
    private FileWriter fw; // On remplace la liste par le Writer
    private boolean firstEvent = true;

    /**
     * Construit un observer JSON et initialise le fichier de sortie.
     * @param filePath chemin du fichier JSON
     * @param algoName nom de l'algorithme
     * @throws IOException si le fichier ne peut pas être créé
     */
    public JsonStateObserver(String filePath, String algoName) throws IOException{
        this.filePath = filePath;
        this.algoName = algoName;

        this.fw = new FileWriter(filePath);
        
        this.fw.write("{\n");
        this.fw.write("  \"algorithm\": \"" + algoName + "\",\n");
        this.fw.write("  \"events\": [\n");
    }

    @Override
    public void startSort(Vector<T> initialState) {
        try {
        this.fw.write("  \"initialState\": [");
        
        // On boucle sur le tableau pour écrire chaque chiffre
        for (int i = 0; i < initialState.size(); i++) {
            this.fw.write(initialState.getElement(i).toString());
            
            // Si c'est pas le dernier, on met une virgule
            if (i < initialState.size() - 1) {
                this.fw.write(",");
            }
        }
        
        this.fw.write("],\n"); // On ferme le tableau et on passe à la suite
        } catch (IOException e) {
            // En cas d'erreur on ne fait rien
        }
    }

    @Override
    public void endSort(Vector<T> finalState,
                        long time,
                        int nbComparisons,
                        int nbAccesses,
                        int nbAssignments) {


        try {
            // On ferme les crochets à la fin
            this.fw.write("\n  ]\n");
            this.fw.write("}\n");
            this.fw.close(); // Très important de fermer !
        } catch (IOException e) {}
    }

    @Override public void comparison(int x1, int x2) {
        // C veut dire: on a comparé ces deux
        writeJsonEvent("comp", x1, x2);
    }
    @Override public void access(int x) {}
    @Override public void assignment(int x, T newX) {}
    @Override public void exchange(int x1, int x2) {
        // ici on enregistre l'échange
        writeJsonEvent("swap", x1, x2);
    }

    /**
     * Écrit un événement JSON dans le fichier.
     * @param type type de l'événement ("comp" ou "swap")
     * @param i    indice du premier élément
     * @param j    indice du second élément
     */
    public void writeJsonEvent(String type, int i, int j) {
        try {
            // Si c'est pas le premier, on met une virgule avant
            if (firstEvent == false) {
                this.fw.write(",\n");
            }
            
            // On écrit le texte 
            this.fw.write("    {\"t\":\"" + type + "\", \"i\":" + i + ", \"j\":" + j + "}");
            
            this.firstEvent = false;
        } catch (IOException e) {}
    }

    /**
     * Copie les éléments du vecteur dans une liste.
     * @param vec le vecteur à copier
     * @return une liste contenant les éléments du vecteur
     */
    private List<T> copyVector(Vector<T> vec) {
        List<T> copy = new ArrayList<>();
        for (int i = 0; i < vec.size(); i++) {
            copy.add(vec.getElement(i));
        }
        return copy;
    }
   
    /**
     * Sauvegarde l'état actuel du vecteur dans le fichier JSON.
     * @param data le vecteur dont l'état est à sauvegarder
     */
    public void saveState(Vector<T> data) {
        try {
            if (!firstEvent) fw.write(",\n");
            fw.write(copyVector(data).toString());
            fw.flush();
            firstEvent = false;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}