package observer;

import generateur.Vector;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonStateObserver<T extends Comparable<T>> implements SortObserver<T> {

    private final String filePath;
    private final List<List<T>> steps = new ArrayList<>();
    private final String algoName; 

    public JsonStateObserver(String filePath, String algoName) {
        this.filePath = filePath;
        this.algoName = algoName;
    }

    @Override
    public void startSort(Vector<T> initialState) {
        steps.add(copyVector(initialState));
    }

    @Override
    public void endSort(Vector<T> finalState,
                        long time,
                        int nbComparisons,
                        int nbAccesses,
                        int nbAssignments) {

        steps.add(copyVector(finalState));

        try (FileWriter fw = new FileWriter(filePath)) {

            fw.write("{\n");
            fw.write("\"algorithm\": \"" + algoName + "\",\n");
            fw.write("\"steps\": [\n");

            for (int i = 0; i < steps.size(); i++) {
                fw.write(steps.get(i).toString());
                if (i < steps.size() - 1) fw.write(",");
                fw.write("\n");
            }

            fw.write("]\n");
            fw.write("}\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override public void comparison(int x1, int x2) {}
    @Override public void access(int x) {}
    @Override public void assignment(int x, T newX) {}
    @Override public void exchange(int x1, int x2) {}

    private List<T> copyVector(Vector<T> vec) {
        List<T> copy = new ArrayList<>();
        for (int i = 0; i < vec.size(); i++) {
            copy.add(vec.getElement(i));
        }
        return copy;
    }
    public void saveState(generateur.Vector<T> data) {
        steps.add(copyVector(data));
    }
}