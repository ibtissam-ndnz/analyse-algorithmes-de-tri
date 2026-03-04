package testsDemos;
import algos.*;
import generateur.*;
import observer.*;

public class DemoString {
    public static void main(String[] args) {
        //Création du vecteur et mélange
        int taille = 20; // taille de vecteur à générer
        Vector<String> data = VectorFactory.createStringVector(taille);
        Generator<String> genStr = new Generator<>(data);
        System.out.println("Vecteur d'origine :\n" + data.afficherVecteur() + "\n");

        //Mélange
        genStr.melangerVecteur(50, 50, 30);

        // Observers
        CsvMetricsObserver<String> csvObserverQuick = new CsvMetricsObserver<>("output/results.csv", "QuickSort");
        CsvMetricsObserver<String> csvObserverBubble = new CsvMetricsObserver<>("output/results.csv", "BubbleSort");
        CsvMetricsObserver<String> csvObserverInsertion = new CsvMetricsObserver<>("output/results.csv", "InsertionSort");
        CsvMetricsObserver<String> csvObserverSelection = new CsvMetricsObserver<>("output/results.csv", "SelectionSort");

        // JSON 
        JsonStateObserver<String> jsonObserverQuick = new JsonStateObserver<>("output/trace_quick.json","QuickSort");
        JsonStateObserver<String> jsonObserverBubble = new JsonStateObserver<>("output/trace_bubble.json","BubbleSort");
        JsonStateObserver<String> jsonObserverInsertion = new JsonStateObserver<>("output/trace_insertion.json","InsertionSort");
        JsonStateObserver<String> jsonObserverSelection = new JsonStateObserver<>("output/trace_selection.json","SelectionSort");

        //Tri rapide
        System.out.println("\n **TRI RAPIDE**");
        AbstractSort<String> sort1 = new QuickSort<String>();
        sort1.addObserver(csvObserverQuick);
        sort1.addObserver(jsonObserverQuick);
        sort1.addObserver(new ConsoleObserver<>()); 
        sort1.sort(data.clone());  // clone pour ne pas modifier l'original
        
        // Tri à bulles
        System.out.println("\n TRI A BULLES");
        AbstractSort<String> sort2 = new BubbleSort<String>();
        sort2.addObserver(csvObserverBubble);
        sort2.addObserver(jsonObserverBubble);
        sort2.addObserver(new ConsoleObserver<>()); 
        sort2.sort(data.clone());

        //Tri insertion
        System.out.println("\n TRI INSERTION");
        AbstractSort<String> sort3 = new InsertionSort<String>();
        sort3.addObserver(csvObserverInsertion);
        sort3.addObserver(jsonObserverInsertion);
        sort3.addObserver(new ConsoleObserver<>()); 
        sort3.sort(data.clone());

        //Tri selection
        System.out.println("\n TRI SELECTION");
        AbstractSort<String> sort4 = new SelectionSort<String>();
        sort4.addObserver(csvObserverSelection);
        sort4.addObserver(jsonObserverSelection);
        sort4.addObserver(new ConsoleObserver<>()); 
        sort4.sort(data.clone());
        
    }
}