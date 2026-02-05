package generateur;

public class DemoTestGenerator {
    public static void main(String[] args){
        int taille = 24;
        Generator gen = new Generator(taille);
        StrVector vect = gen.melangerVecteur(50, "");

        for (int i=0; i<taille; i++) {
            System.out.print(vect.getElement(i) + "  ");
        }
        System.out.println("\nDeordered");
    }
}
//Génerer un generateur de taille 'taille'