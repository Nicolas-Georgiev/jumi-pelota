package fuego;

import java.awt.*;

public class Spark {
    public float x, y;
    public float vx, vy;
    public int life;
    public final Color color;

    public Spark(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.vx = (float) (Math.random() * 0.6 - 0.3);
        this.vy = (float) (Math.random() * -1.5 - 0.5);
        this.life = 30 + (int)(Math.random() * 30);
        this.color = new Color(255, 200 + (int)(Math.random() * 55), 50);
    }

    public void update() {
        x += vx;
        y += vy;
        vy += 0.05; // gravedad inversa suave
        life--;
    }

    public boolean isAlive() {
        return life > 0;
    }
}
