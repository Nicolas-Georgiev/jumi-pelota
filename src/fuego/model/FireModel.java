package fuego.model;

import java.util.Random;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FireModel {
    private final int width;
    private final int height;
    public final int[] pixelTemperature;
    private final Random random = new Random();
    private final List<FlameBurst> bursts = new ArrayList<>();
    private int burstCooldown = 0;

    public FireModel(int width, int height) {
        this.width = width;
        this.height = height;
        this.pixelTemperature = new int[width * height];
        igniteBase();
    }

    private void igniteBase() {
        for (int x = 0; x < width; x++) {
            int baseIndex = (height - 1) * width + x;
            pixelTemperature[baseIndex] = random.nextInt(2) == 0 ? 1023 : random.nextInt(600);
        }
    }

    public void evolveTemperature() {
        // Propagación del calor
        for (int row = height - 2; row > 4; row--) {
            int iniRow = width * row;
            int iniBelowRow = iniRow + width;

            for (int col = 2; col < width - 2; col++) {
                int pos = iniRow + col;
                int posBelow = iniBelowRow + col;

                pixelTemperature[pos] = (int) (
                        (pixelTemperature[pos - 1] * 1.0 +
                                pixelTemperature[pos] * 1.2 +
                                pixelTemperature[pos + 1] * 1.0 +
                                pixelTemperature[posBelow - 1] * 0.5 +
                                pixelTemperature[posBelow] * 0.5 +
                                pixelTemperature[posBelow + 1] * 0.5) / 4.7 - 3.5
                );

                if (pixelTemperature[pos] < 0) pixelTemperature[pos] = 0;
                else if (pixelTemperature[pos] > 1023) pixelTemperature[pos] = 1023;
            }
        }

        // Oscilación en la base
        for (int x = 0; x < width; x++) {
            int baseIndex = (height - 1) * width + x;
            pixelTemperature[baseIndex] = random.nextInt(2) == 0 ? 1023 : random.nextInt(600);
        }

        // Efectos especiales
        triggerBurst();
        applyBursts();
    }

    private void triggerBurst() {
        if (random.nextInt(100) < 3) {
            int col = 5 + random.nextInt(width - 10);
            int burstWidth = 14 + random.nextInt(10);
            int burstHeight = 35 + random.nextInt(15);
            bursts.add(new FlameBurst(col, burstWidth, burstHeight));
        }
    }

    private void applyBursts() {
        Iterator<FlameBurst> it = bursts.iterator();
        while (it.hasNext()) {
            FlameBurst b = it.next();
            b.update();

            for (int dx = -b.width / 2; dx <= b.width / 2; dx++) {
                int burstCol = b.col + dx;
                if (burstCol < 2 || burstCol >= width - 2) continue;

                for (int dy = 0; dy < b.currentHeight; dy++) {
                    int row = height - 1 - dy;
                    if (row < 0) break;

                    int pos = row * width + burstCol;
                    int temp = 700 - (dy * 8) - (Math.abs(dx) * 5);
                    pixelTemperature[pos] = Math.max(pixelTemperature[pos], Math.max(0, temp));
                }
            }

            if (!b.isAlive()) it.remove();
        }
    }

    public int getTemperature(int x, int y) {
        return pixelTemperature[y * width + x];
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
}