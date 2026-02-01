package generateur;

public class DemoTestGenerator {
    public static void main(String[] args){
        int taille = 100;
        Generator gen = new Generator(taille);
        IntVector vect = gen.melangerVecteur(100, "F");

        for (int i=0; i<taille; i++) {
            System.out.println(vect.getElement(i));
        }
    }
}
//Génerer un generateur de taille 'taille'