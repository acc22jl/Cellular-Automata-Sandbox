package rules;

import java.awt.image.BufferedImage;

public class SimulationContext {
    private BufferedImage canvas;
    private int[][] timeLeft;

    public SimulationContext(BufferedImage canvas, int width, int height) {
        this.canvas = canvas;
        timeLeft = new int[height][width];
    }

    public BufferedImage getCanvas() {
        return canvas;
    }

    public void setCanvas(BufferedImage canvas) {
        this.canvas = canvas;
    }

    public int[][] getTimeLeft() {
        return timeLeft;
    }


}
