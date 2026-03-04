package testsDemos;

import generateur.*;

public class DemoGeneratorString {
    public static void main(String[] args){
        int taille = 10;
        Vector<String> vStr = VectorFactory.createStringVector(taille);
        Generator<String> genStr = new Generator<>(vStr);

        System.out.println("Génération de String:");
        System.out.println("Ordered : Avant mélange");
        System.out.println(vStr.afficherVecteur());

        genStr.melangerVecteur(50, 80, 50);

        System.out.println(vStr.afficherVecteur());
        System.out.println("Deordered : Après mélange");
    }
}
