public interface GenerateurDeDonnees {
    /**
     * initialise le générateur.
     */
    void init(Config config);

    /**
     * Génère un nouveau tableau d'entiers selon la configuration courante.
     */
    int[] generer();

    /**
     * Optionnel : description textuelle du type de générateur.
     */
    String getGenerateur();
}
