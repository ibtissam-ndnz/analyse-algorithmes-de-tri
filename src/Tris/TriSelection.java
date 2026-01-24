public class TriSelection {

    public static void triParSelection(int[] tableau) {
        int n = tableau.length;

        for (int i = 0; i < n - 1; i++) {
            int indiceMin = i;

            for (int j = i + 1; j < n; j++) {
                if (tableau[j] < tableau[indiceMin]) {
                    indiceMin = j;
                }
            }
            int temp = tableau[i];
            tableau[i] = tableau[indiceMin];
            tableau[indiceMin] = temp;
        }
    }

    public static void afficherTableau(int[] tableau) {
        for (int valeur : tableau) {
            System.out.print(valeur + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] tableau = {64, 25, 12, 22, 11};

        System.out.println("Avant le tri :");
        afficherTableau(tableau);

        triParSelection(tableau);

        System.out.println("Après le tri :");
        afficherTableau(tableau);
    }
}

