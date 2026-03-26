package testsDemos;
import java.io.File;
import java.io.IOException;

import algos.*;
import generateur.*;
import observer.*;

public class DemoInteger {
    public static void main(String[] args) throws IOException{

        // On définit le dossier de sortie par rapport à l'endroit où le programme s'exécute
        String folderPath = "output"; 
        File outputDir = new File(folderPath);

        // On crée le dossier s'il n'existe pas (évite la FileNotFoundException)
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        int[] tailles  = {10, 50, 100, 500, 1000};
        double[] taux  = {0, 25, 50, 75, 100};
        double pivot   = 80;
        double spread  = 20;

        for (int taille : tailles) {
            for (double t : taux) {
                System.out.println("Test : Taille=" + taille + " | Désordre=" + t + "%");
                Vector<Integer> data = VectorFactory.createIntegerVector(taille);
                Generator<Integer> genInt = new Generator<>(data);
                genInt.melangerVecteur(t, pivot, spread);

                CsvMetricsObserver<Integer> csvObserverQuick     = new CsvMetricsObserver<>(folderPath + "/results.csv", "QuickSort",     taille, t, pivot, spread);
                CsvMetricsObserver<Integer> csvObserverBubble    = new CsvMetricsObserver<>(folderPath + "/results.csv", "BubbleSort",    taille, t, pivot, spread);
                CsvMetricsObserver<Integer> csvObserverInsertion = new CsvMetricsObserver<>(folderPath + "/results.csv", "InsertionSort", taille, t, pivot, spread);
                CsvMetricsObserver<Integer> csvObserverSelection = new CsvMetricsObserver<>(folderPath + "/results.csv", "SelectionSort", taille, t, pivot, spread);

                JsonStateObserver<Integer> jsonObserverQuick     = new JsonStateObserver<>(folderPath + "/trace_quick.json",     "QuickSort");
                JsonStateObserver<Integer> jsonObserverBubble    = new JsonStateObserver<>(folderPath + "/trace_bubble.json",     "BubbleSort");
                JsonStateObserver<Integer> jsonObserverInsertion = new JsonStateObserver<>(folderPath + "/trace_insertion.json",  "InsertionSort");
                JsonStateObserver<Integer> jsonObserverSelection = new JsonStateObserver<>(folderPath + "/trace_selection.json",  "SelectionSort");

                //System.out.println("\n **TRI RAPIDE**");
                AbstractSort<Integer> sort1 = new QuickSort<Integer>();
                sort1.addObserver(csvObserverQuick);
                sort1.addObserver(jsonObserverQuick);
                sort1.sort(data.clone());

                //System.out.println("\n TRI A BULLES");
                AbstractSort<Integer> sort2 = new BubbleSort<Integer>();
                sort2.addObserver(csvObserverBubble);
                sort2.addObserver(jsonObserverBubble);
                sort2.sort(data.clone());

               // System.out.println("\n TRI INSERTION");
                AbstractSort<Integer> sort3 = new InsertionSort<Integer>();
                sort3.addObserver(csvObserverInsertion);
                sort3.addObserver(jsonObserverInsertion);
                sort3.sort(data.clone());

               // System.out.println("\n TRI SELECTION");
                AbstractSort<Integer> sort4 = new SelectionSort<Integer>();
                sort4.addObserver(csvObserverSelection);
                sort4.addObserver(jsonObserverSelection);
               // sort4.addObserver(new ConsoleObserver<>());
                sort4.sort(data.clone());

            }  // fin for taux
        }  // fin for tailles
    }  // fin main
}  // fin classe