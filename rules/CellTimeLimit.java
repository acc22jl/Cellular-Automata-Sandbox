package rules;

import java.awt.*;
import java.awt.image.BufferedImage;

//TODO potentially extremely simplify this class to basically only set the time limit
// could simplify the logic to a great extent

public class CellTimeLimit extends Rule {
    private int timeLimit;
    private int[][] timeLeft;

    public CellTimeLimit(BufferedImage canvas, int timeLimit, int[][] timeLeft) {
        this.canvas = canvas;
        this.timeLimit = timeLimit;
        this.timeLeft = timeLeft;
        ruleType = "CellTimeLimit";
    }

    public void setTimeLimit(int timeLimit) {
        this.timeLimit = timeLimit;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    public BufferedImage applyRule() {
        for (int x=0; x<canvas.getWidth(); x++) {
            for (int y=0; y<canvas.getHeight(); y++) {
                if (canvas.getRGB(x, y) == Color.BLACK.getRGB()) {
                    if (timeLeft[y][x] == 0) {
                        timeLeft[y][x] = timeLimit;
                    }
                    else if (timeLeft[y][x] == 1) {
                        timeLeft[y][x]--;
                        canvas.setRGB(x, y, Color.WHITE.getRGB());
                    }
                    else {
                        timeLeft[y][x]--;
                    }
                }
            }
        }
        return canvas;
    }
}
