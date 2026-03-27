package vue;

import controler.SortControler;
import generateur.Vector;
import observer.SortObserver;
import algos.AbstractSort;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class MainGUI extends JFrame {

    private final SortControler ctrl = new SortControler();
    private int[] displayData = new int[0];
    private Thread sortThread;
    private volatile boolean running = false;
    private volatile int delayMs = 10;

    private final DrawPanel drawPanel = new DrawPanel();
    private final JComboBox<String> algoBox = new JComboBox<>(new String[]{
        "BubbleSort", "SelectionSort", "InsertionSort", "HeapSort", "MergeSort", "ShellSort", "QuickSort"
    });
    private final JTextField tailleField   = new JTextField("100", 5);
    private final JSlider   speedSlider    = new JSlider(1, 100, 50);
    private final JSlider   desordreSlider = new JSlider(0, 100, 50);
    private final JSlider   pivotSlider    = new JSlider(0, 100, 50);
    private final JSlider   spreadSlider   = new JSlider(0, 100, 50);
    private final JButton   genBtn         = new JButton("Générer");
    private final JButton   sortBtn        = new JButton("Trier");
    private final JButton   stopBtn        = new JButton("Stop");
    private final JButton   graphBtn       = new JButton("📊 Graphiques");
    private final JLabel    statusLabel    = new JLabel("Prêt");

    public MainGUI() {
        setTitle("Visualiseur de Tri");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        add(drawPanel, BorderLayout.CENTER);

        JPanel controls = new JPanel(new GridLayout(2, 1));

        JPanel ligne1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        ligne1.add(new JLabel("Algo:"));    ligne1.add(algoBox);
        ligne1.add(new JLabel("Taille:"));  ligne1.add(tailleField);
        ligne1.add(new JLabel("Vitesse:")); ligne1.add(speedSlider);
        ligne1.add(genBtn);
        ligne1.add(sortBtn);
        ligne1.add(stopBtn);
        ligne1.add(graphBtn);
        ligne1.add(statusLabel);

        JPanel ligne2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        ligne2.add(new JLabel("Désordre %:")); ligne2.add(withValue(desordreSlider));
        ligne2.add(new JLabel("Pivot %:"));    ligne2.add(withValue(pivotSlider));
        ligne2.add(new JLabel("Spread %:"));   ligne2.add(withValue(spreadSlider));

        controls.add(ligne1);
        controls.add(ligne2);
        add(controls, BorderLayout.SOUTH);

        genBtn.addActionListener(e -> generer());
        sortBtn.addActionListener(e -> trier());
        stopBtn.addActionListener(e -> stop());
        graphBtn.addActionListener(e -> lancerGraphiques());
        speedSlider.addChangeListener(e -> delayMs = 101 - speedSlider.getValue());

        statusLabel.setText("Cliquez sur Générer");
    }

    private JPanel withValue(JSlider slider) {
        JLabel lbl = new JLabel(slider.getValue() + "%");
        slider.setPreferredSize(new Dimension(120, 20));
        slider.addChangeListener(e -> lbl.setText(slider.getValue() + "%"));
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        p.add(slider); p.add(lbl);
        return p;
    }

    private int getTaille() {
        try { return Math.max(2, Integer.parseInt(tailleField.getText().trim())); }
        catch (NumberFormatException e) { return 100; }
    }

    // === GÉNÉRATION via SortControler ===
    private void generer() {
        stop();
        int taille      = getTaille();
        double desordre = desordreSlider.getValue();
        double pivot    = pivotSlider.getValue();   
        double spread   = spreadSlider.getValue();  

        Vector<Integer> data = ctrl.prepareData(taille, desordre, pivot, spread);
        updateDisplay(data);
        statusLabel.setText("Généré (" + taille + " éléments)");
    }

    private void updateDisplay(Vector<Integer> v) {
        displayData = new int[v.size()];
        for (int i = 0; i < v.size(); i++) displayData[i] = v.getElement(i);
        drawPanel.repaint();
    }

    // === TRI via SortControler ===
    private void trier() {
        stop();
        running = true;

        int taille      = getTaille();
        double desordre = desordreSlider.getValue();
        double pivot    = pivotSlider.getValue()   ;
        double spread   = spreadSlider.getValue()  ;

        // On régénère un vecteur frais pour le tri
        final Vector<Integer> data = ctrl.prepareData(taille, desordre, pivot, spread);
        updateDisplay(data);

        String algo = (String) algoBox.getSelectedItem();
        AbstractSort<Integer> sort = ctrl.createSort(algo);
        final int seuil = Math.max(1, getTaille() / 100);

        // Observer GUI : rafraîchit le panel à chaque échange/assignation
        sort.addObserver(new SortObserver<Integer>() {
            private int opCount = 0; 

            private void refresh(Vector<Integer> v) {
                int[] arr = new int[v.size()];
                for (int i = 0; i < v.size(); i++) arr[i] = v.getElement(i);
                SwingUtilities.invokeLater(() -> {
                    displayData = arr;  // ← assignation DANS l'EDT
                    drawPanel.repaint();
                });
                try { Thread.sleep(delayMs); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }

            public void startSort(Vector<Integer> initial)               { refresh(initial); }
            public void endSort(Vector<Integer> f, long t, int c, int a, int as) { refresh(f); }
            public void comparison(int i1, int i2)                       {}
            public void access(int i)                                    {}
            public void assignment(int i, Integer val) {
                opCount++;
                if (opCount % 500 == 0) refresh(data); 
            }
            public void exchange(int i1, int i2) {
                opCount++;
                if (opCount % 500 == 0) refresh(data); 
            }
        });

        sortThread = new Thread(() -> {
            sort.sort(data);
            SwingUtilities.invokeLater(() -> statusLabel.setText("Terminé !"));
        });
        sortThread.setDaemon(true);
        sortThread.start();
        statusLabel.setText("Tri en cours : " + algo);
    }

    private void stop() {
        running = false;
        if (sortThread != null) sortThread.interrupt();
    }

    private void lancerGraphiques() {
        statusLabel.setText("Génération des graphiques...");
        graphBtn.setEnabled(false);
        new Thread(() -> {
            try {
                ProcessBuilder pb = new ProcessBuilder("python3", "src/model/visualisation/visualisation_tri.py");
                pb.inheritIO();
                int exit = pb.start().waitFor();
                SwingUtilities.invokeLater(() -> {
                    graphBtn.setEnabled(true);
                    if (exit == 0) {
                        statusLabel.setText("Graphiques générés !");
                        JOptionPane.showMessageDialog(this, "Graphiques générés dans output/graphs/", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        statusLabel.setText("Erreur Python (code " + exit + ")");
                        JOptionPane.showMessageDialog(this, "Erreur.\nVérifiez la console.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                });
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
                SwingUtilities.invokeLater(() -> { graphBtn.setEnabled(true); statusLabel.setText("Erreur : " + e.getMessage()); });
            }
        }).start();
    }

    class DrawPanel extends JPanel {
        DrawPanel() { setBackground(Color.BLACK); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (displayData.length == 0) return;
            int w = getWidth(), h = getHeight();
            int barW = Math.max(1, w / displayData.length);
            int max = 0;
            for (int v : displayData) if (v > max) max = v;
            g.setColor(Color.WHITE);
            for (int i = 0; i < displayData.length; i++) {
                int barH = (int)((double) displayData[i] / max * h);
                g.fillRect(i * barW, h - barH, barW - 1, barH);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}