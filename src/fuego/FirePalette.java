package fuego;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class FirePalette {
    //Aqui se guardan los colores de la paleta
    private final List<ColorPoint> points = new ArrayList<>();

    // Añadir color asociado a una temperatura
    public void addTargetColor(int temperature, Color color) {
        points.add(new ColorPoint(temperature, color));
    }

    // Obtener color interpolado según temperatura
    public Color getColor(int temp) {
        if (points.isEmpty()) return Color.BLACK;
        if (temp <= points.get(0).temperature) return points.get(0).color;

        // 2. Recorremos todos los puntos de la paleta
        //    para encontrar entre qué dos temperaturas está el valor recibido.
        for (int i = 0; i < points.size() - 1; i++) {
            ColorPoint a = points.get(i);
            ColorPoint b = points.get(i + 1);
            if (temp <= b.temperature) {
                float ratio = (float)(temp - a.temperature) / (b.temperature - a.temperature);
                int r = (int)(a.color.getRed() + ratio * (b.color.getRed() - a.color.getRed()));
                int g = (int)(a.color.getGreen() + ratio * (b.color.getGreen() - a.color.getGreen()));
                int bVal = (int)(a.color.getBlue() + ratio * (b.color.getBlue() - a.color.getBlue()));
                return new Color(r, g, bVal);
            }
        }

        return points.get(points.size() - 1).color;
    }

    // Punto de color con temperatura asociada
    private static class ColorPoint {
        int temperature;
        Color color;

        ColorPoint(int temperature, Color color) {
            this.temperature = temperature;
            this.color = color;
        }
    }
}
