package controler;

import java.util.ArrayList;
import java.util.List;
import algos.*;
import generateur.*;
import observer.*;

public class SortControler {
    private int delay = 50;
    private Vector<Integer> currentData;
    private List<SortObserver<Integer>> observers = new ArrayList<>();

    public void setDelay(int delay) { this.delay = delay; }
    public int getDelay() { return delay; }

    public void addObserver(SortObserver<Integer> obs) {
        observers.add(obs);
    }

    public AbstractSort<Integer> createSort(String name) {
        return switch (name) {
            case "BubbleSort"    -> new BubbleSort<>();
            case "InsertionSort" -> new InsertionSort<>();
            case "SelectionSort" -> new SelectionSort<>();
            case "ShellSort"     -> new ShellSort<>();
            case "HeapSort"      -> new HeapSort<>();
            case "MergeSort"     -> new MergeSort<>();
            default              -> new QuickSort<>();
        };
    }

    public Vector<Integer> prepareData(int taille, double t, double pivot, double spread) {
        Vector<Integer> data = VectorFactory.createIntegerVector(taille);
        new Generator<>(data).melangerVecteur(t, pivot, spread);
        return data;
    }

    public void generer(int taille, double desordre, double pivot, double spread) {
        currentData = prepareData(taille, desordre, pivot, spread);
        notifyStart(currentData);
    }

    public Vector<Integer> getCurrentData() { return currentData; }

    private void notifyStart(Vector<Integer> data) {
        for (SortObserver<Integer> obs : observers) {
            obs.startSort(data);
        }
    }
}