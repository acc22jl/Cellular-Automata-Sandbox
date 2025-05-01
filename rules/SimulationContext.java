package rules;

import java.awt.image.BufferedImage;

public class SimulationContext {
    private BufferedImage canvas;
    private int[][] timeLeft;
    private double[][] fuel;

    public SimulationContext(BufferedImage canvas, int width, int height) {
        this.canvas = canvas;
        timeLeft = new int[height][width];

        fuel = new double[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                fuel[i][j] = 100;
            }
        }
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

    public double[][] getFuel() {
        return fuel;
    }
}
