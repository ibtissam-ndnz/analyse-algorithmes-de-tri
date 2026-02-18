package generateur;

public class DemoTestGenerator {
    public static void main(String[] args){

        // -------Voici la manière d'utiliser et générer §§§ REGARGEZ ::::::::
        int taille = 20;
        Vector<Integer> vInt = VectorFactory.createIntegerVector(taille);
        Generator<Integer> genInt = new Generator<>(vInt);

        System.out.println("Avant tri Integer:");
        System.out.println("\nOrdered");
        for (int i=0; i<taille; i++) {
            System.out.print(vInt.getElement(i) + "  ");
        }
        System.out.println();

        genInt.melangerVecteur(50, "F");

        for (int i=0; i<taille; i++) {
            System.out.print(vInt.getElement(i) + "  ");
        }
        System.out.println("\nDeordered");
    }
}
//Génerer un generateur de taille 'taille'
//Bon, j'avoue les commentaires c'est un peu lourd ! Déso :)
