package testsDemos;
import algos.*;
import generateur.*;
import observer.*;

public class DemoInteger {
    public static void main(String[] args) {
        // Tailles à tester (pour avoir les courbes)
        int[] tailles = {20, 50, 100, 200, 500};

        for (int taille : tailles) {

            System.out.println("\n Taille = " + taille);
            System.out.println("\n");

			Vector<Integer> data = VectorFactory.createIntegerVector(taille);
			Generator<Integer> genInt = new Generator<>(data);
			System.out.println("Vecteur d'origine :\n" + data.afficherVecteur() + "\n");


			//Mélange
			genInt.melangerVecteur(50, "F");

			// Observers
			CsvMetricsObserver<Integer> csvObserverQuick = new CsvMetricsObserver<>("output/results.csv", "QuickSort");
			CsvMetricsObserver<Integer> csvObserverBubble = new CsvMetricsObserver<>("output/results.csv", "BubbleSort");
			CsvMetricsObserver<Integer> csvObserverInsertion = new CsvMetricsObserver<>("output/results.csv", "InsertionSort");
			CsvMetricsObserver<Integer> csvObserverSelection = new CsvMetricsObserver<>("output/results.csv", "SelectionSort");


			// JSON 
			JsonStateObserver<Integer> jsonObserverQuick = new JsonStateObserver<>("output/trace_quick_"     + taille + ".json","QuickSort");
			JsonStateObserver<Integer> jsonObserverBubble = new JsonStateObserver<>("output/trace_bubble_"     + taille + ".json","BubbleSort");
			JsonStateObserver<Integer> jsonObserverInsertion = new JsonStateObserver<>("output/trace_insertion_"     + taille + ".json","InsertionSort");
			JsonStateObserver<Integer> jsonObserverSelection = new JsonStateObserver<>("output/trace_selection_" + taille + ".json","SelectionSort");

			//Tri rapide
			System.out.println("\n **TRI RAPIDE**");
			AbstractSort<Integer> sort1 = new QuickSort<Integer>();
			sort1.addObserver(csvObserverQuick);
			sort1.addObserver(jsonObserverQuick);
			sort1.addObserver(new ConsoleObserver<>()); 
			sort1.sort(data.clone());  // clone pour ne pas modifier l'original
			
			// Tri à bulles
			System.out.println("\n TRI A BULLES");
			AbstractSort<Integer> sort2 = new BubbleSort<Integer>();
			sort2.addObserver(csvObserverBubble);
			sort2.addObserver(jsonObserverBubble);
			sort2.addObserver(new ConsoleObserver<>()); 
			sort2.sort(data.clone());

			//Tri insertion
			System.out.println("\n TRI INSERTION");
			AbstractSort<Integer> sort3 = new InsertionSort<Integer>();
			sort3.addObserver(csvObserverInsertion);
			sort3.addObserver(jsonObserverInsertion);
			sort3.addObserver(new ConsoleObserver<>()); 
			sort3.sort(data.clone());

			//Tri selection
			System.out.println("\n TRI SELECTION");
			AbstractSort<Integer> sort4 = new SelectionSort<Integer>();
			sort4.addObserver(csvObserverSelection);
			sort4.addObserver(jsonObserverSelection);
			sort4.addObserver(new ConsoleObserver<>()); 
			sort4.sort(data.clone());
			
		}
}
}











