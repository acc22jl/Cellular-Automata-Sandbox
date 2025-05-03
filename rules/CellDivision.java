package rules;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class CellDivision extends Rule{

    private double divisionProbability;
    private State currentState;
    private State childState;
    private final Random rand = new Random();
    private SimulationContext simulationContext;


    public CellDivision(BufferedImage canvas, double divisionProbability, double probability, State currentState, State childState, SimulationContext simulationContext) {
        this.canvas = canvas;
        this.divisionProbability = divisionProbability;
        this.probability = probability;
        this.currentState = currentState;
        this.childState = childState;
        this.simulationContext = simulationContext;
        ruleType = "CellDivision";
    }

    private boolean hasEmptySpace(int x, int y) {
        for (int xoffset = -1; xoffset <= 1; xoffset+=2) {
            int xcheck = x + xoffset;
            if (xcheck < 0 || xcheck >= canvas.getWidth()) {
                continue;
            }
            if (canvas.getRGB(xcheck, y) != currentState.getColour().getRGB()) {
                return true;
            }
        }
        for (int yoffset = -1; yoffset <= 1; yoffset+=2) {
            int ycheck = y + yoffset;
            if (ycheck < 0 || ycheck >= canvas.getHeight()) {
                continue;
            }
            if (canvas.getRGB(x, ycheck) != currentState.getColour().getRGB()) {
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
                if (canvas.getRGB(xcheck, ycheck) != currentState.getColour().getRGB()) {
                    if (simulationContext.getFuel()[y][x] >= childState.getFuelCost()) {
                        result.setRGB(xcheck, ycheck, childState.getColour().getRGB());
                        simulationContext.getTimeLeft()[ycheck][xcheck] = 0;
                        simulationContext.getFuel()[y][x] -= childState.getFuelCost();
                    }
                    break;
                }
            }
        }
    }

    @Override public BufferedImage applyRule() {
        if (rand.nextDouble() < probability) {
            BufferedImage result = new BufferedImage(canvas.getWidth(), canvas.getHeight(), BufferedImage.TYPE_INT_RGB);
            for (int x = 0; x < canvas.getWidth(); x++) {
                for (int y = 0; y < canvas.getHeight(); y++) {
                    result.setRGB(x, y, canvas.getRGB(x, y));
                }
            }

            for (int x = 0; x < canvas.getWidth(); x++) {
                for (int y = 0; y < canvas.getHeight(); y++) {

                    if (canvas.getRGB(x, y) == currentState.getColour().getRGB() && hasEmptySpace(x, y) && rand.nextDouble() < divisionProbability) {
                        setChildCell(x, y, result);
                    }

                }
            }
            return result;
        }
        else {
            return canvas;
        }
    }

    public void setDivisionProbability(double divisionProbability) {
        this.divisionProbability = divisionProbability;
    }

    public double getDivisionProbability() {
        return divisionProbability;
    }

    @Override
    public String toString() {
        return "CellDivision{" +
                "divisionProbability=" + divisionProbability +
                ", childState=" + childState +
                ", probability=" + probability +
                '}';
    }
}
