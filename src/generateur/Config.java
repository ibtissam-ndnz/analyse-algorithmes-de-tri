public class Config {
    private int size;  // taille du tableau
    private int minValue;
    private int maxValue;
    private double niveauDeDesordre; //le niveau de desordre //on peut dire que le desordre est uniforme, au debut du tableau, a la fin, au milieu, etc...
    
    
    // ici je vais completer les constructeurs, getters et setters (a faire) !!!
    public int getSize() {
        return size;
    }

    public int getMinValue() {
        return minValue;
    }

    public int getMaxValue() {
        return maxValue;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setMinValue(int minValue) {
        this.minValue = minValue;
    }

    public void setMaxValue(int maxValue) {
        this.maxValue = maxValue;
    }

    public void niveauDeDesordre(double niveauDeDesordre) {
        this.niveauDeDesordre = niveauDeDesordre;
    }
}
