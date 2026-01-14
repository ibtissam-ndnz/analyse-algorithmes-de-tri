public class GenerateurAleatoire implements GenerateurDeDonnees {
    
    private Config config;

    @Override
    public void init(Config config) {
        this.config = config;
    }

    @Override
    public int[] generer() {
        int[] data = new int[config.getSize()];
        java.util.Random rand = new java.util.Random();
        for (int i = 0; i < data.length; i++) {
            data[i] = config.getMinValue()
                      + rand.nextInt(config.getMaxValue() - config.getMinValue() + 1);
        }
        // apres on va implementer le niveau de desordre
        return data;
    }

    @Override
    public String getGenerateur() {
        return "Aleatoire";
    }
}
