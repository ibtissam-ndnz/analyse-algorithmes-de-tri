package generateur;
import java.util.*;


public class VectorFactory {
    public static Vector<Integer> createIntegerVector(int size) {
        ArrayList<Integer> data = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            data.add(Integer.valueOf(i));
        }
        return new ArrayVector<>(data);
    }

    public static Vector<String> createStringVector(int size) {
        //Taille d'un String du vecteur
        final int TAILLE_MOTS = 4;
        final char[] ALPHABET = {
            'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
        }; 
        ArrayList<String> data = new ArrayList<>(size);
        Random rand = new Random();

        for (int i = 0; i < size; i++) {
            StringBuilder mot = new StringBuilder();
            for (int j = 0; j < TAILLE_MOTS; j++) {
                // Choisir un caractère aléatoire dans ALPHABET
                char c = ALPHABET[rand.nextInt(ALPHABET.length)];
                mot.append(c);
            }
            data.add(mot.toString());
        }
        // Trier le vecteur avant de le renvoyer 
        Collections.sort(data);
        return new ArrayVector<>(data);
    }
}
