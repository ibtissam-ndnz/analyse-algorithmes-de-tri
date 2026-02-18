package testsDemos;
import algos.*;
import generateur.*;
import observer.*;

public class DemoString {
    public static void main(String[] args) {
        //Création du vecteur et mélange
        int taille = 10; // taille de vecteur à générer
        Vector<String> data = VectorFactory.createStringVector(taille);
        Generator<String> genStr = new Generator<>(data);

        //Mélange
        genStr.melangerVecteur(50, "F");
                
        //Tri rapide
        System.out.println("\n **TRI RAPIDE**");
        AbstractSort<String> sort1 = new QuickSort<String>();
        sort1.addObserver(new ConsoleObserver<String>());
        sort1.sort(data.clone());  // clone pour ne pas modifier l'original
        
        // Tri à bulles
        System.out.println("\n TRI A BULLES");
        AbstractSort<String> sort2 = new BubbleSort<String>();
        sort2.addObserver(new ConsoleObserver<String>());
        sort2.sort(data.clone());

        //Tri insertion
        System.out.println("\n TRI INSERTION");
        AbstractSort<String> sort3 = new InsertionSort<String>();
        sort3.addObserver(new ConsoleObserver<String>());
        sort3.sort(data.clone());

        //Tri selection
        System.out.println("\n TRI SELECTION");
        AbstractSort<String> sort4 = new SelectionSort<String>();
        sort4.addObserver(new ConsoleObserver<String>());
        sort4.sort(data.clone());
        
    }
}