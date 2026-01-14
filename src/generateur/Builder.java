public class Builder {
    private GenerateurDeDonnees generator;

    public void setGenerator(GenerateurDeDonnees generator) {
        this.generator = generator;
    }

    public int[] buildDataset(Config config) {
        generator.init(config);
        return generator.generer();
    }
}
