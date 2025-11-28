package fuego;

import fuego.model.FireModel;
import fuego.view.FirePalette;
import fuego.view.FireView;
import fuego.controller.FireController;
import javax.swing.*;
import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        int width = 300;
        int height = 200;

        // Configurar paleta de colores
        FirePalette palette = new FirePalette();
        palette.addTargetColor(0,     new Color(0, 0, 0));
        palette.addTargetColor(100,   new Color(29, 18, 18));
        palette.addTargetColor(150,   new Color(80, 0, 0));
        palette.addTargetColor(300,   new Color(180, 50, 0));
        palette.addTargetColor(500,   new Color(255, 140, 0));
        palette.addTargetColor(700,   new Color(255, 200, 50));
        palette.addTargetColor(900,   new Color(255, 255, 180));
        palette.addTargetColor(1023,  new Color(255, 255, 255));

        // Crear componentes MVC
        FireModel model = new FireModel(width, height);
        FireView view = new FireView(model, palette);
        new FireController(model, view);

        // Configurar ventana
        JFrame frame = new JFrame("Llama de Chimenea");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}