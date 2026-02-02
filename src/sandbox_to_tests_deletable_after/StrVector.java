package generateur;
import java.util.*;

public class StrVector implements Vector<String>{
    final int TAILLE_MOTS = 10;
    final char[] ALPHABET = {
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 
        'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'
    };

    public ArrayList<String> vector = new ArrayList<String>(0);
    
    //Constructeur 
    public StrVector(int taille){
        this.vector = new ArrayList<String>(taille);
        Random rand = new Random();

        // Génération des mots
        for (int i = 0; i < taille; i++) {
            StringBuilder mot = new StringBuilder();
            for (int j = 0; j < this.TAILLE_MOTS; j++) {
                // Choisir un caractère aléatoire dans ALPHABET
                char c = ALPHABET[rand.nextInt(ALPHABET.length)];
                mot.append(c);
            }
            this.vector.add(mot.toString());
        }
        // Trier une première fois pour partir d'une base
        Collections.sort(this.vector);
        System.out.println("Ordered");
        for (int i=0; i<taille; i++) {
            System.out.print(this.getElement(i) + "  ");
        }
    }


    @Override
    public void echanger(int i, int j) {
        String a = vector.get(i);
        String b = vector.get(j);
        String tmp = a;
        vector.set(i, b);
        vector.set(j, tmp);
    }
    @Override 
    public String getElement(int position){
        return this.vector.get(position);
    }
}
