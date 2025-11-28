package fuego.model;

public class FlameBurst {
    int col;
    int width;
    int maxHeight;
    int currentHeight;
    int life;

    public FlameBurst(int col, int width, int maxHeight) {
        this.col = col;
        this.width = width;
        this.maxHeight = maxHeight + 1;
        this.currentHeight = 0;
        this.life = 20;
    }

    public boolean isAlive() {
        return life > 0;
    }

    public void update() {
        if (currentHeight < maxHeight) {
            currentHeight += 1;
        }
        life--;
    }
}