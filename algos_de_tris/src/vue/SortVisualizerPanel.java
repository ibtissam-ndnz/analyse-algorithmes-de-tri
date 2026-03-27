package vue;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class SortVisualizerPanel extends JPanel {
    private int[] data = {};

    public void setData(int[] data) {
        this.data = data.clone();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (data.length == 0) return;
        int w = getWidth(), h = getHeight();
        int max = Arrays.stream(data).max().getAsInt();
        int barW = w / data.length;
        for (int i = 0; i < data.length; i++) {
            int barH = (int)((double) data[i] / max * h);
            g.setColor(Color.BLUE);
            g.fillRect(i * barW, h - barH, barW - 1, barH);
        }
    }
}