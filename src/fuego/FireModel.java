package fuego;

import java.util.Random;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FireModel {
    private final int width;
    private final int height;
    public final int[] pixelTemperature;
    private final Random random = new Random();
    private final List<Integer> flameBursts = new ArrayList<>();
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
            // Genera picos aleatorios como llamas
            pixelTemperature[baseIndex] = random.nextInt(2) == 0 ? 1023 : random.nextInt(600);
        }
    }
    private void triggerFlameBursts() {
        if (burstCooldown > 0) {
            burstCooldown--;
            return;
        }

        flameBursts.clear();
        int numBursts = 2 + random.nextInt(3); // 2 a 4 columnas

        for (int i = 0; i < numBursts; i++) {
            int col = 3 + random.nextInt(width - 6);
            flameBursts.add(col);
        }

        burstCooldown = 30 + random.nextInt(50); // espera entre ráfagas
    }
    private void applyFlameBursts() {
        for (int col : flameBursts) {
            int burstWidth = 6 + random.nextInt(4); // ancho de la nube
            int burstHeight = 25 + random.nextInt(10); // altura de la nube

            for (int dx = -burstWidth / 2; dx <= burstWidth / 2; dx++) {
                int burstCol = col + dx;
                if (burstCol < 2 || burstCol >= width - 2) continue;

                for (int dy = 0; dy < burstHeight; dy++) {
                    int row = height - 1 - dy;
                    if (row < 0) break;

                    int pos = row * width + burstCol;
                    int temp = 1023 - (dy * 20) - (Math.abs(dx) * 15); // se enfría al subir y alejarse del centro
                    pixelTemperature[pos] = Math.max(pixelTemperature[pos], Math.max(0, temp));
                }
            }
        }
    }
    private void triggerInstantBurst() {
        // Probabilidad baja de que ocurra un burst
        if (random.nextInt(100) < 4) { // ~4% de probabilidad por frame
            int col = 5 + random.nextInt(width - 10);
            int burstWidth = 12 + random.nextInt(8);   // más ancho (12–20 px)
            int burstHeight = 20 + random.nextInt(10); // altura moderada

            for (int dx = -burstWidth / 2; dx <= burstWidth / 2; dx++) {
                int burstCol = col + dx;
                if (burstCol < 2 || burstCol >= width - 2) continue;

                for (int dy = 0; dy < burstHeight; dy++) {
                    int row = height - 1 - dy;
                    if (row < 0) break;

                    int pos = row * width + burstCol;

                    // Temperatura más suave, no tan intensa
                    int temp = 900 - (dy * 10) - (Math.abs(dx) * 8);

                    // Evitamos valores negativos
                    pixelTemperature[pos] = Math.max(pixelTemperature[pos], Math.max(0, temp));
                }
            }
        }
    }






    public void evolveTemperature() {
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
                                pixelTemperature[posBelow + 1] * 0.5) / 4.7
                                - 3.5 // Decadencia más agresiva
                );

                if (pixelTemperature[pos] < 0) pixelTemperature[pos] = 0;
                else if (pixelTemperature[pos] > 1023) pixelTemperature[pos] = 1023;
            }
        }

        // Oscilación en la base para que las llamas cambien
        for (int x = 0; x < width; x++) {
            int baseIndex = (height - 1) * width + x;
            pixelTemperature[baseIndex] = random.nextInt(2) == 0 ? 1023 : random.nextInt(600);
        }
       /* triggerInstantBurst();
        applyFlameBursts();*/
        triggerBurst();
        applyBursts();


    }
    // -----------------------------
    // BURSTS
    // -----------------------------
    private void triggerBurst() {
        if (random.nextInt(100) < 3) { // probabilidad baja
            int col = 5 + random.nextInt(width - 10);
            int burstWidth = 14 + random.nextInt(10);   // más ancho (14–24 px)
            int burstHeight = 35 + random.nextInt(15);  // altura moderada-alta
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

                    // Menos intensidad, más cálido
                    int temp = 700 - (dy * 8) - (Math.abs(dx) * 5);

                    pixelTemperature[pos] = Math.max(pixelTemperature[pos], Math.max(0, temp));
                }
            }

            // Se disipa rápido después de subir
            if (!b.isAlive()) it.remove();
        }
    }


    public int getTemperature(int x, int y) {
        return pixelTemperature[y * width + x];
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    class FlameBurst {
        int col;
        int width;
        int maxHeight;
        int currentHeight;
        int life;

        FlameBurst(int col, int width, int maxHeight) {
            this.col = col;
            this.width = width;
            this.maxHeight = maxHeight+1;
            this.currentHeight = 0;
            this.life = 20; // dura más tiempo que antes
        }

        boolean isAlive() {
            return life > 0;
        }

        void update() {
            if (currentHeight < maxHeight) {
                currentHeight += 1; // sube más lento (antes era 4)
            }
            life--;
        }
    }


}
