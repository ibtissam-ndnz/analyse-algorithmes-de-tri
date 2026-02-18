package generateur;
import java.util.*;

//<Todo>
/*
-Faire même chose que Integer pour adapter aux String
-créer une classe abstraite ou mère au dessus de StrVector et IntVector
-paramétrage de la classe Generator pour lui spécifier un type de vecteur
-avoir en attribut l'objet Vecteur ? selon le type spécifié, créer le vecBase


+ on verra plus tard, mais besoin d'iterateur pour les algos de tris ???
*/

public class Generator <T extends Comparable<T>> {
    private Vector<T> vector;
    private Random random = new Random();
    private int tailleVecteur;

    public Generator(Vector<T> vector) {
        this.vector = vector;
        this.tailleVecteur = vector.size();
    }

    //Génère un vecteur de T, int par exemple de taille prédéfinie au constructeur
    //Comment généraliser avec le <> ?

    //Vecteur de base selon le type ??? Plus besoin ??
    // public Vector<T> genVecDeBase(){
    //     Vector<T> vecteur = new Vector<T>(this.tailleVecteur);
    //     return vecteur;
    // }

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

    //Ecrire Méth echanger() dans les vceteurs
}


