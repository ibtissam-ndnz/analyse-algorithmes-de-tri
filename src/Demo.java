import algos.*;
import observer.*;

public class Demo {
    public static void main(String[] args) {
        int[] data = {83, 21, 18, 25, 6, 11, 8};
                
        //Tri rapide
        System.out.println("\n **TRI RAPIDE**");
        AbstractSort sort1 = new QuickSort();
        sort1.addObserver(new ConsoleObserver());
        sort1.sort(data.clone());  // clone pour ne pas modifier l'original
        
        // Tri à bulles
        System.out.println("\n TRI A BULLES");
        AbstractSort sort2 = new BubbleSort();
        sort2.addObserver(new ConsoleObserver());
        sort2.sort(data.clone());

        //Tri insertion
        System.out.println("\n TRI INSERTION");
        AbstractSort sort3 = new InsertionSort();
        sort3.addObserver(new ConsoleObserver());
        sort3.sort(data.clone());

        //Tri selection
        System.out.println("\n TRI SELECTION");
        AbstractSort sort4 = new SelectionSort();
        sort4.addObserver(new ConsoleObserver());
        sort4.sort(data.clone());
        
    }
}
