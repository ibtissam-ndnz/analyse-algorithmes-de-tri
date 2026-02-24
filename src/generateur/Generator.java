package generateur;
import java.util.*;

//Finalement la classe ci joue seulement un role de désordonneur
public class Generator <T extends Comparable<T>> {
    private Vector<T> vector;
    private Random random = new Random();

    public Generator(Vector<T> vector) {
        this.vector = vector;
    }

    // Mélanger le vecteur avec les paramètres spécifique : taux de désordres (en pourcentage) et position de désordre (string début, milieu ou fin)
    public void melangerVecteur(double tauxDesordre, String positionDesordre){
        int n = this.vector.size();
        int nbEchanges = (int)(n * tauxDesordre / 100.0);

        int deb = 0;
        int fin = n;

        switch (positionDesordre) {
            case "D":
                fin = n / 3;
                break;

            case "M":
                deb = n / 3;
                fin = 2 * n / 3;
                break;

            case "F":
                deb = 2 * n / 3;
                break;

            default:
                break;
        }

        for (int i = 0; i < nbEchanges; i++) {
            int i1 = random.nextInt(fin - deb) + deb;
            int i2 = random.nextInt(fin - deb) + deb;
            this.vector.echangerElements(i1, i2);
        }
    }        
}
