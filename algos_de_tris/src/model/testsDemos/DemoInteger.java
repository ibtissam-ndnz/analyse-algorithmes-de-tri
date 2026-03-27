package testsDemos;
import java.io.File;
import java.io.IOException;

import algos.*;
import generateur.*;
import observer.*;

public class DemoInteger {
    public static void main(String[] args) throws IOException {

        // On définit le dossier de sortie par rapport à l'endroit où le programme s'exécute
        String folderPath = "output"; 
        File outputDir = new File(folderPath);

        // On crée le dossier s'il n'existe pas (évite la FileNotFoundException)
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        // Définition des valeurs
        int[] tailles  = {10, 100, 500, 1000, 10000};
        double[] taux  = {0, 25, 50, 75, 100};
        double[] pivots = {20, 50, 80};  // Liste des pivots
        double[] spreads = {25, 50};     // Liste des spreads
        // Boucles imbriquées pour parcourir tailles, taux, pivots et spreads
        for (int taille : tailles) {
            for (double t : taux) {
                for (double pivot : pivots) {
                    for (double spread : spreads) {
                        System.out.println("Test : Taille=" + taille + " | Désordre=" + t + "% | Pivot=" + pivot + " | Spread=" + spread);

                        // Générer les données
                        Vector<Integer> data = VectorFactory.createIntegerVector(taille);
                        Generator<Integer> genInt = new Generator<>(data);
                        genInt.melangerVecteur(t, pivot, spread);

                        // Observateurs CSV
                        CsvMetricsObserver<Integer> csvObserverQuick     = new CsvMetricsObserver<>(folderPath + "/results.csv", "QuickSort",     taille, t, pivot, spread);
                        CsvMetricsObserver<Integer> csvObserverBubble    = new CsvMetricsObserver<>(folderPath + "/results.csv", "BubbleSort",    taille, t, pivot, spread);
                        CsvMetricsObserver<Integer> csvObserverInsertion = new CsvMetricsObserver<>(folderPath + "/results.csv", "InsertionSort", taille, t, pivot, spread);
                        CsvMetricsObserver<Integer> csvObserverSelection = new CsvMetricsObserver<>(folderPath + "/results.csv", "SelectionSort", taille, t, pivot, spread);
                        CsvMetricsObserver<Integer> csvObserverHeap      = new CsvMetricsObserver<>(folderPath + "/results.csv", "HeapSort",    taille, t, pivot, spread);
                        CsvMetricsObserver<Integer> csvObserverMerge     = new CsvMetricsObserver<>(folderPath + "/results.csv", "MergeSort", taille, t, pivot, spread);
                        CsvMetricsObserver<Integer> csvObserverShell     = new CsvMetricsObserver<>(folderPath + "/results.csv", "ShellSort", taille, t, pivot, spread);


                        // Observateurs JSON
                        JsonStateObserver<Integer> jsonObserverQuick     = new JsonStateObserver<>(folderPath + "/trace_quick.json",     "QuickSort");
                        JsonStateObserver<Integer> jsonObserverBubble    = new JsonStateObserver<>(folderPath + "/trace_bubble.json",     "BubbleSort");
                        JsonStateObserver<Integer> jsonObserverInsertion = new JsonStateObserver<>(folderPath + "/trace_insertion.json",  "InsertionSort");
                        JsonStateObserver<Integer> jsonObserverSelection = new JsonStateObserver<>(folderPath + "/trace_selection.json",  "SelectionSort");
                        JsonStateObserver<Integer> jsonObserverHeap    = new JsonStateObserver<>(folderPath + "/trace_heap.json",     "HeapSort");
                        JsonStateObserver<Integer> jsonObserverMerge = new JsonStateObserver<>(folderPath + "/trace_merge.json",  "MergeSort");
                        JsonStateObserver<Integer> jsonObserverShell = new JsonStateObserver<>(folderPath + "/trace_shell.json",  "ShellSort");

                        // Tri QuickSort
                        AbstractSort<Integer> sort1 = new QuickSort<Integer>();
                        sort1.addObserver(csvObserverQuick);
                        //sort1.addObserver(jsonObserverQuick);
                        sort1.sort(data.clone());

                        // Tri BubbleSort
                        AbstractSort<Integer> sort2 = new BubbleSort<Integer>();
                        sort2.addObserver(csvObserverBubble);
                        //sort2.addObserver(jsonObserverBubble);
                        sort2.sort(data.clone());

                        // Tri InsertionSort
                        AbstractSort<Integer> sort3 = new InsertionSort<Integer>();
                        sort3.addObserver(csvObserverInsertion);
                        //sort3.addObserver(jsonObserverInsertion);
                        sort3.sort(data.clone());

                        // Tri SelectionSort
                        AbstractSort<Integer> sort4 = new SelectionSort<Integer>();
                        sort4.addObserver(csvObserverSelection);
                        //sort4.addObserver(jsonObserverSelection);
                        sort4.sort(data.clone());

                        // Tri HeapSort
                        AbstractSort<Integer> sort5 = new HeapSort<Integer>();
                        sort5.addObserver(csvObserverHeap);
                        //sort5.addObserver(jsonObserverHeap);
                        sort5.sort(data.clone());

                        // Tri MergeSort
                        AbstractSort<Integer> sort6 = new MergeSort<Integer>();
                        sort6.addObserver(csvObserverMerge);
                        //sort6.addObserver(jsonObserverMerge);
                        sort6.sort(data.clone());

                        // Tri ShellSort
                        AbstractSort<Integer> sort7 = new ShellSort<Integer>();
                        sort7.addObserver(csvObserverShell);
                        //sort7.addObserver(jsonObserverShell);
                        sort7.sort(data.clone());
                    } // fin boucle spread
                } // fin boucle pivot
            } // fin boucle taux
        } // fin boucle tailles
    } // fin main
} // fin classe