package testsDemos;

import generateur.*;

public class DemoGeneratorString {
    public static void main(String[] args){
        int taille = 10;
        Vector<String> vStr = VectorFactory.createStringVector(taille);
        Generator<String> genStr = new Generator<>(vStr);

        System.out.println("Avant tri String:");
        System.out.println("\nOrdered");
        for (int i=0; i<taille; i++) {
            System.out.print(vStr.getElement(i) + "  ");
        }
        System.out.println();

        genStr.melangerVecteur(50, "F");

        for (int i=0; i<taille; i++) {
            System.out.print(vStr.getElement(i) + "  ");
        }
        System.out.println("\nDeordered");
    }
}
