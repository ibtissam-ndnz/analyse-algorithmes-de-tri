package testsDemos;
import generateur.*;

public class DemoGeneratorInteger {
    public static void main(String[] args){

        // -------Voici la manière d'utiliser et générer des données grâce au générateur
        int taille = 20;
        Vector<Integer> vInt = VectorFactory.createIntegerVector(taille);
        Generator<Integer> genInt = new Generator<>(vInt);

        System.out.println("Génération de Integer:");
        System.out.println("Ordered : Avant mélange");       
        System.out.println(vInt.afficherVecteur());

        genInt.melangerVecteur(50, 80, 50);
        
        System.out.println(vInt.afficherVecteur());
        System.out.println("Deordered : Après mélange");
    }
}
