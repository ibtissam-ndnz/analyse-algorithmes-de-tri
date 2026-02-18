package testsDemos;
import algos.*;
import generateur.*;
import observer.*;

public class DemoInteger {
    public static void main(String[] args) {
        //Création du vecteur et mélange
        int taille = 20; // taille de vecteur à générer
        Vector<Integer> data = VectorFactory.createIntegerVector(taille);
        Generator<Integer> genInt = new Generator<>(data);

        //Mélange
        genInt.melangerVecteur(50, "F");
                
        //Tri rapide
        System.out.println("\n **TRI RAPIDE**");
        AbstractSort<Integer> sort1 = new QuickSort<Integer>();
        sort1.addObserver(new ConsoleObserver<Integer>());
        sort1.sort(data.clone());  // clone pour ne pas modifier l'original
        
        // Tri à bulles
        System.out.println("\n TRI A BULLES");
        AbstractSort<Integer> sort2 = new BubbleSort<Integer>();
        sort2.addObserver(new ConsoleObserver<Integer>());
        sort2.sort(data.clone());

        //Tri insertion
        System.out.println("\n TRI INSERTION");
        AbstractSort<Integer> sort3 = new InsertionSort<Integer>();
        sort3.addObserver(new ConsoleObserver<Integer>());
        sort3.sort(data.clone());

        //Tri selection
        System.out.println("\n TRI SELECTION");
        AbstractSort<Integer> sort4 = new SelectionSort<Integer>();
        sort4.addObserver(new ConsoleObserver<Integer>());
        sort4.sort(data.clone());
        
    }
}












