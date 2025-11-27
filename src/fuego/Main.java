package fuego;

import javax.swing.*;
import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        int width = 300;
        int height = 200;
        FirePalette palette = new FirePalette();
        palette.addTargetColor(0,     new Color(0, 0, 0));           // fondo negro
        palette.addTargetColor(100,     new Color(29, 18, 18));           // fondo negro
        palette.addTargetColor(150,   new Color(80, 0, 0));          // rojo oscuro
        palette.addTargetColor(300,   new Color(180, 50, 0));        // naranja quemado
        palette.addTargetColor(500,   new Color(255, 140, 0));       // naranja brillante
        palette.addTargetColor(700,   new Color(255, 200, 50));      // amarillo fuego
        palette.addTargetColor(900,   new Color(255, 255, 180));     // blanco cálido
        palette.addTargetColor(1023,  new Color(255, 255, 255));     // blanco puro





        FireModel model = new FireModel(width, height);
        FireView view = new FireView(model,palette);
        new FireController(model, view);

        JFrame frame = new JFrame("Llama de Chimenea");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
