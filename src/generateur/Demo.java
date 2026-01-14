public class Demo{
    public static void main(String[] args) {
        Config config = new Config();
        config.setSize(10);
        config.setMinValue(0);
        config.setMaxValue(100);
        config.niveauDeDesordre(0.0);
        
        GenerateurDeDonnees gen = new GenerateurAleatoire();
        gen.init(config);
        
        int[] data = gen.generer();
        
        // pour l'afficher
        for (int x : data) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}