package observer;

import generateur.Vector;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonStateObserver<T extends Comparable<T>> implements SortObserver<T> {

    private final String filePath;
    private final String algoName;
    //private final List<List<T>> steps = new ArrayList<>();
    private FileWriter fw; // On remplace la liste par le Writer
    private boolean firstEvent = true;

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
        //steps.add(copyVector(initialState));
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

        // steps.add(copyVector(finalState));

        // try (FileWriter fw = new FileWriter(filePath)) {

        //     fw.write("{\n");
        //     fw.write("\"algorithm\": \"" + algoName + "\",\n");
        //     fw.write("\"steps\": [\n");

        //     for (int i = 0; i < steps.size(); i++) {
        //         fw.write(steps.get(i).toString());
        //         if (i < steps.size() - 1) fw.write(",");
        //         fw.write("\n");
        //     }

        //     fw.write("]\n");
        //     fw.write("}\n");

        // } catch (IOException e) {
        //     e.printStackTrace();
        // }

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

    private List<T> copyVector(Vector<T> vec) {
        List<T> copy = new ArrayList<>();
        for (int i = 0; i < vec.size(); i++) {
            copy.add(vec.getElement(i));
        }
        return copy;
    }
    /** public void saveState(generateur.Vector<T> data) {
    //     steps.add(copyVector(data));
    // }**/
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