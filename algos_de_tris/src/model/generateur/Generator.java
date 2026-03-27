package generateur;
import java.util.*;

/**
 * Permet de désordonnner un vecteur trié selon des paramètres configurables.
 *
 * @param <T> le type des éléments, doit être comparable
 */

//Finalement la classe ci joue seulement un role de désordonneur
public class Generator <T extends Comparable<T>> {
    private Vector<T> vector;
    private Random random = new Random();

    /**
     * Construit un générateur pour le vecteur donné.
     * @param vector le vecteur à désordonner
     */
    public Generator(Vector<T> vector) {
        this.vector = vector;
    }

     /**
     * Mélange le vecteur selon un taux de désordre et une zone ciblée.
     * @param tauxDesordre pourcentage d'échanges à effectuer
     * @param pivot        position centrale de la zone de désordre (en pourcentage)
     * @param spread       étendue de la zone autour du pivot (en pourcentage)
     */
    
    // Mélanger le vecteur avec les paramètres spécifique : taux de désordres (en pourcentage) et position de désordre (string début, milieu ou fin)
    public void melangerVecteur(double tauxDesordre, double pivot, double spread){
        int n = this.vector.size();
        int nbEchanges = (int)(n * tauxDesordre / 100.0);

        int posPivot = (int) (pivot * n /100.0);
        int posSpread = (int) (spread * n /100.0);

        int deb = (int) (posPivot - posSpread);
        int fin = (int) (posPivot + posSpread);

        deb = deb < 0 ? 0 : deb;
        fin = fin > n ? n : fin;

        if (fin - deb <= 0) return;

        for (int i = 0; i < nbEchanges; i++) {
            int i1 = random.nextInt(fin - deb) + deb;
            int i2 = random.nextInt(fin - deb) + deb;
            this.vector.echangerElements(i1, i2);
        }
    }        
}
