package fuego.view;

import fuego.model.FireModel;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

public class FireView extends JPanel {
    private final FireModel model;
    private final FirePalette palette;

    public FireView(FireModel model, FirePalette palette) {
        this.model = model;
        this.palette = palette;
        setPreferredSize(new Dimension(model.getWidth(), model.getHeight()));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int y = 0; y < model.getHeight(); y++) {
            for (int x = 0; x < model.getWidth(); x++) {
                int temp = model.getTemperature(x, y);
                Color color = palette.getColor(temp);
                g.setColor(color);
                g.fillRect(x, y, 1, 1);
            }
        }
    }
}