package generateur;
import java.util.*;

/**
 * Fabrique de vecteurs triés prêts à être désordonnés.
 * Fournit des méthodes statiques pour créer des vecteurs d'entiers ou de chaînes.
 */
public class VectorFactory {

    /**
     * Crée un vecteur d'entiers triés de 0 à size-1.
     * @param size la taille du vecteur
     * @return le vecteur d'entiers
     */
    public static Vector<Integer> createIntegerVector(int size) {
        ArrayList<Integer> data = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            data.add(Integer.valueOf(i));
        }
        return new ArrayVector<>(data);
    }

    /**
     * Crée un vecteur de chaînes aléatoires de 4 caractères, triées alphabétiquement.
     * @param size la taille du vecteur
     * @return le vecteur de chaînes
     */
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
