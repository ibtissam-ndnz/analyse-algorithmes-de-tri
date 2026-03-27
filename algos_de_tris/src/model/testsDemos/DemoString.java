package testsDemos;
import java.io.File;
import java.io.IOException;

import algos.*;
import generateur.*;
import observer.*;

public class DemoString {
    public static void main(String[] args) throws IOException{

        // On définit le dossier de sortie par rapport à l'endroit où le programme s'exécute
        String folderPath = "output"; 
        File outputDir = new File(folderPath);

        // On crée le dossier s'il n'existe pas (évite la FileNotFoundException)
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        // Définition des valeurs
        int[] tailles  = {10, 50, 100, 500, 1000};
        double[] taux  = {0, 25, 50, 75, 100};
        double[] pivots = {20, 40, 50, 60, 80};  // Liste des pivots
        double[] spreads = {25, 50, 75};     // Liste des spreads

        // Boucles imbriquées pour parcourir tailles, taux, pivots et spreads
        for (int taille : tailles) {
            for (double t : taux) {
                for (double pivot : pivots) {
                    for (double spread : spreads) {
                        System.out.println("Test : Taille=" + taille + " | Désordre=" + t + "% | Pivot=" + pivot + " | Spread=" + spread);

                        // Générer les données
                        Vector<String> data = VectorFactory.createStringVector(taille);
                        Generator<String> genStr = new Generator<>(data);
                        genStr.melangerVecteur(t, pivot, spread);

                        // Observateurs CSV
                        CsvMetricsObserver<String> csvObserverQuick     = new CsvMetricsObserver<>("output/results.csv", "QuickSort",     taille, t, pivot, spread);
                        CsvMetricsObserver<String> csvObserverBubble    = new CsvMetricsObserver<>("output/results.csv", "BubbleSort",    taille, t, pivot, spread);
                        CsvMetricsObserver<String> csvObserverInsertion = new CsvMetricsObserver<>("output/results.csv", "InsertionSort", taille, t, pivot, spread);
                        CsvMetricsObserver<String> csvObserverSelection = new CsvMetricsObserver<>("output/results.csv", "SelectionSort", taille, t, pivot, spread);

                        // Observateurs JSON
                        JsonStateObserver<String> jsonObserverQuick     = new JsonStateObserver<>("output/trace_quick.json",     "QuickSort");
                        JsonStateObserver<String> jsonObserverBubble    = new JsonStateObserver<>("output/trace_bubble.json",    "BubbleSort");
                        JsonStateObserver<String> jsonObserverInsertion = new JsonStateObserver<>("output/trace_insertion.json", "InsertionSort");
                        JsonStateObserver<String> jsonObserverSelection = new JsonStateObserver<>("output/trace_selection.json", "SelectionSort");

                        // Tri QuickSort
                        AbstractSort<String> sort1 = new QuickSort<String>();
                        sort1.addObserver(csvObserverQuick);
                        sort1.addObserver(jsonObserverQuick);
                        sort1.sort(data.clone());

                        // Tri BubbleSort
                        AbstractSort<String> sort2 = new BubbleSort<String>();
                        sort2.addObserver(csvObserverBubble);
                        sort2.addObserver(jsonObserverBubble);
                        sort2.sort(data.clone());

                        // Tri InsertionSort
                        AbstractSort<String> sort3 = new InsertionSort<String>();
                        sort3.addObserver(csvObserverInsertion);
                        sort3.addObserver(jsonObserverInsertion);
                        sort3.sort(data.clone());

                        // Tri SelectionSort
                        AbstractSort<String> sort4 = new SelectionSort<String>();
                        sort4.addObserver(csvObserverSelection);
                        sort4.addObserver(jsonObserverSelection);
                        sort4.sort(data.clone());
                    } // fin boucle spread
                } // fin boucle pivot
            } // fin boucle taux
        } // fin boucle tailles
    }  // fin main
}  // fin classe