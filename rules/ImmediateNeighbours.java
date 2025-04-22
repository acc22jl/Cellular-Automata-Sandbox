package rules;

import java.awt.*;
import java.awt.image.BufferedImage;

public class ImmediateNeighbours extends Rule {

    int minNeighbours;
    int maxNeighbours;

    public ImmediateNeighbours(BufferedImage canvas, int minNeighbours) {
        this.canvas = canvas;
        this.minNeighbours = minNeighbours;
        maxNeighbours = 8;
        ruleType = "ImmediateNeighbours";
    }

    public ImmediateNeighbours(BufferedImage canvas, int minNeighbours, int maxNeighbours, double probability) {
        this.canvas = canvas;
        this.minNeighbours = minNeighbours;
        this.maxNeighbours = maxNeighbours;
        this.probability = probability;
        ruleType = "ImmediateNeighbours";
    }

    @Override public BufferedImage applyRule() {
        BufferedImage result = new BufferedImage(canvas.getWidth(), canvas.getHeight(), BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < canvas.getWidth(); x++) {
            for (int y= 0; y < canvas.getHeight(); y++) {

                int counter = 0;

                for (int xoffset = -1; xoffset <= 1; xoffset++) {
                    for (int yoffset = -1; yoffset <= 1; yoffset++) {
                        if (xoffset == 0 && yoffset == 0) {
                            continue;
                        }

                        int xcheck = x + xoffset;
                        int ycheck = y + yoffset;

                        if (xcheck >= 0 && xcheck < canvas.getWidth() && ycheck >= 0 && ycheck < canvas.getHeight()) {
                            if (canvas.getRGB(xcheck, ycheck) == Color.BLACK.getRGB()) {
                                counter++;
                            }
                        }
                    }
                }

                if (counter >= minNeighbours && counter <= maxNeighbours) {
                    result.setRGB(x, y, Color.BLACK.getRGB());
                }
                else{
                    result.setRGB(x, y, Color.WHITE.getRGB());
                }
            }
        }

        canvas = result;
        return canvas;
    }

    @Override
    public String toString() {
        return("ImmediateNeighbours, " + minNeighbours + ", " + maxNeighbours + ", " + probability);
    }
}
