package rules;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class CellDivision extends Rule{

    double divisionProbability;
    Random rand = new Random();


    public CellDivision(BufferedImage canvas, double divisionProbability) {
        this.canvas = canvas;
        this.divisionProbability = divisionProbability;
        this.ruleType = "CellDivision";
    }

    private boolean hasEmptySpace(int x, int y) {
        for (int xoffset = -1; xoffset <= 1; xoffset+=2) {
            int xcheck = x + xoffset;
            if (xcheck < 0 || xcheck >= canvas.getWidth()) {
                continue;
            }
            if (canvas.getRGB(xcheck, y) == Color.WHITE.getRGB()) {
                return true;
            }
        }
        for (int yoffset = -1; yoffset <= 1; yoffset+=2) {
            int ycheck = y + yoffset;
            if (ycheck < 0 || ycheck >= canvas.getHeight()) {
                continue;
            }
            if (canvas.getRGB(x, ycheck) == Color.WHITE.getRGB()) {
                return true;
            }
        }
        return false;
    }

    private void setChildCell(int x, int y, BufferedImage result) {
        while (true) {

            int cell = rand.nextInt(4);
            int xcheck = x;
            int ycheck = y;

            switch (cell) {
                case 0:
                    xcheck -= 1;
                    break;
                case 1:
                    xcheck += 1;
                    break;
                case 2:
                    ycheck -= 1;
                    break;
                case 3:
                    ycheck += 1;
                    break;
            }
            if (!(xcheck < 0 || xcheck >= canvas.getWidth() || ycheck < 0 || ycheck >= canvas.getHeight())) {
                if (canvas.getRGB(xcheck, ycheck) == Color.WHITE.getRGB()) {
                    result.setRGB(xcheck, ycheck, Color.BLACK.getRGB());
                    break;
                }
            }
        }
    }

    @Override public BufferedImage applyRule() {
        BufferedImage result = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);

        //Create a copy of the current canvas so new child cells don't create another child in the same iteration
        Graphics2D g = result.createGraphics();
        g.drawImage(canvas, 0, 0, null);
        g.dispose();

        for (int x = 0; x < canvas.getWidth(); x++) {
            for (int y = 0; y < canvas.getHeight(); y++) {

                if (canvas.getRGB(x, y) == Color.BLACK.getRGB() && hasEmptySpace(x, y) && rand.nextDouble() < divisionProbability) {
                    setChildCell(x, y, result);
                }

            }
        }
        return result;
    }

}
