package observer;

import java.util.*;

public class ConsoleObserver implements SortObserver {

    private int allComparisons = 0;
    private int allAccesses = 0;
    private int allAssignments = 0;

    @Override
    public void startSort(int[] initialState) {
        System.out.println("   DÉBUT DU TRI");
        System.out.println("   Etat initial : " + Arrays.toString(initialState));
        System.out.println("   Nombre d'éléments : " + initialState.length + "\n");
    }

    @Override
    public void endSort(int[] finalState, long times, 
                           int comparisons, int access, int assignment) {
        System.out.println("   \nTRI TERMINÉ !");
        System.out.println("   Etat final : " + Arrays.toString(finalState));
        System.out.println("   Temps : " + (times / 1000000.0) + " ms");
        System.out.println("   \nANALYSES");
        System.out.println("   Comparaisons : " + comparisons);
        System.out.println("   Accès : " + access);
        System.out.println("   Assignations : " + assignment);
        System.out.println("   \n**********************************************  ");
    }

    @Override
    public void comparison(int x1, int x2) {
        allComparisons++;

        if (allComparisons <= 10) {
            if (x2 == -1) {
            System.out.println("   Comparaison : case " + x1 + " et PIVOT");
            } else {
            System.out.println("   Comparaison : case " + x1 + " et case " + x2);
            }
        }
    }

    @Override
    public void access(int x) {
        allAccesses++;
    }

    @Override
    public void assignment(int x, int newX) {
        allAssignments++;
    }

    @Override
    public void exchange(int x1, int x2) {
        System.out.println("   Echange : case " + x1 + " et case " + x2);
    }
}
