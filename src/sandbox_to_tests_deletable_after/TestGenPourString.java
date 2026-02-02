package sandbox_to_tests_deletable_after;
import java.util.*;
import generateur.*;

//<Todo>
/*
-Faire même chose que Integer pour adapter aux String
-créer une classe abstraite ou mère au dessus de StrVector et StrVector
-paramétrage de la classe Generator pour lui spécifier un type de vecteur
-avoir en attribut l'objet Vecteur ? selon le type spécifié, créer le vecBase


+ on verra plus tard, mais besoin d'iterateur pour les algos de tris ???
*/

public class TestGenPourString {
    private int tailleVecteur;
    public TestGenPourString(int tailleVec){
        this.tailleVecteur = tailleVec;
    }

    //Génère un vecteur de T, int par exemple de taille prédéfinie au constructeur
    //Comment généraliser avec le <> ?

    //changer vecBase par Intbase et Stringbase et sera appelé le bon après en fct° de l'arg type de Generator
    public StrVector genVecDeBase(){
        StrVector vecteur = new StrVector(this.tailleVecteur);
        return vecteur;
    }

    // Mélanger le vecteur avec les paramètres spécifique : taux de désordres (en pourcentage) et position de désordre (string début, milieu ou fin)
    public StrVector melangerVecteur(double tauxDesordre, String positionDesordre){
        int posDebutMel = 0;
        int posFinMel = 0;
        switch(positionDesordre){
            case "D" : 
                posDebutMel = 0;
                posFinMel = (int) Math.round(this.tailleVecteur*(1.0/3.0));
                break;
            case "M" : 
                posDebutMel = (int) Math.round(this.tailleVecteur*(1.0/3.0));
                posFinMel = (int) Math.round(this.tailleVecteur*(2.0/3.0));
                break;
            case "F" : 
                posDebutMel = (int) Math.round(this.tailleVecteur*(2.0/3.0));
                posFinMel = this.tailleVecteur-1;
                break;
            default :
                posDebutMel = 0;
                posFinMel = this.tailleVecteur -1;
        }
        // appelle melangerAux() avec les indices deb et fin relatifs à la partie à mélanger du tb, et du tauxDésordre
        StrVector resultat = melangerAux(tauxDesordre, posDebutMel, posFinMel);
        return resultat;
    }

    public StrVector melangerAux(double tauxDesordre, int deb, int fin){
        tauxDesordre /= 100;
        double nbEchanges = ((this.tailleVecteur * tauxDesordre) /2);
        Random rand = new Random();
        StrVector vecteur = genVecDeBase();
        for(int i=0; i<nbEchanges; i++){
            int i1 = rand.nextInt(deb, fin);
            int i2 = rand.nextInt(deb, fin);
            vecteur.echanger(i1, i2);
        }
        return vecteur;
    }

    //Ecrire Méth echanger() dans les vceteurs


    //Test
    public static void main(String[] args){
        int taille = 10;
        TestGenPourString gen = new TestGenPourString(taille);
        StrVector vect = gen.melangerVecteur(25, "F");
        System.out.println("");
        
        for (int i=0; i<taille; i++) {
            System.out.print(vect.getElement(i) + "  ");
        }
        System.out.println("");
        System.out.println("Désorder");
        //StrVector vect = gen.melangerVecteur(0, "");
    }
////à débuger --> Dans tous les cas ça renvoie un truc trié - à corriger 
//ps i'm just a little bit tired and falling asleep
//see you soon :)





}