package rules;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class ImmediateNeighbours extends Rule {

    int minNeighbours;
    int maxNeighbours;
    State currentState;
    State underpopulationState;
    State inBoundState;
    State overpopulationState;
    boolean ignoreUnderpopulation;
    boolean ignoreOverpopulation;

    public ImmediateNeighbours(BufferedImage canvas, int minNeighbours, int maxNeighbours, double probability, State currentState,
                                State underpopulationState, State inBoundState, State overpopulationState, SimulationContext simulationContext,
                                    boolean ignoreUnderpopulation, boolean ignoreOverpopulation) {
        this.canvas = canvas;

        if (minNeighbours < 0) {
            this.minNeighbours = 0;
        }
        else if (minNeighbours > 8) {
            this.minNeighbours = 8;
        }
        else {
            this.minNeighbours = minNeighbours;
        }

        if (maxNeighbours < 0) {
            this.maxNeighbours = 0;
        }
        else if (maxNeighbours > 8) {
            this.maxNeighbours = 8;
        }
        else if (minNeighbours > maxNeighbours) {
            this.maxNeighbours = minNeighbours;
        }
        else {
            this.maxNeighbours = maxNeighbours;
        }

        this.probability = probability;
        this.currentState = currentState;
        this.underpopulationState = underpopulationState;
        this.inBoundState = inBoundState;
        this.overpopulationState = overpopulationState;
        this.simulationContext = simulationContext;
        this.ignoreUnderpopulation = ignoreUnderpopulation;
        this.ignoreOverpopulation = ignoreOverpopulation;
        ruleType = "ImmediateNeighbours";
    }

    @Override public BufferedImage applyRule() {
        BufferedImage result = new BufferedImage(canvas.getWidth(), canvas.getHeight(), BufferedImage.TYPE_INT_RGB);
        Random rand = new Random();
        if (rand.nextDouble() < probability) {

            for (int x = 0; x < canvas.getWidth(); x++) {
                for (int y = 0; y < canvas.getHeight(); y++) {
                    result.setRGB(x, y, canvas.getRGB(x, y));
                }
            }

            for (int x = 0; x < canvas.getWidth(); x++) {
                for (int y = 0; y < canvas.getHeight(); y++) {

                    int counter = 0;

                    for (int xoffset = -1; xoffset <= 1; xoffset++) {
                        for (int yoffset = -1; yoffset <= 1; yoffset++) {
                            if (xoffset == 0 && yoffset == 0) {
                                continue;
                            }

                            int xcheck = x + xoffset;
                            int ycheck = y + yoffset;

                            if (xcheck >= 0 && xcheck < canvas.getWidth() && ycheck >= 0 && ycheck < canvas.getHeight()) {
                                if (canvas.getRGB(xcheck, ycheck) == currentState.getColour().getRGB()) {
                                    counter++;
                                }
                            }
                        }
                    }


                    if (counter >= minNeighbours && counter <= maxNeighbours) {
                        if (simulationContext.getFuel()[y][x] >= inBoundState.getFuelCost()) {
                            result.setRGB(x, y, inBoundState.getColour().getRGB());
                            if (simulationContext.getCanvas().getRGB(x, y) != inBoundState.getColour().getRGB()) {
                                simulationContext.getTimeLeft()[y][x] = 0;
                            }
                            simulationContext.getFuel()[y][x] -= inBoundState.getFuelCost();
                        }
                    } else if (counter < minNeighbours && !ignoreUnderpopulation) {
                        if (simulationContext.getFuel()[y][x] >= underpopulationState.getFuelCost()) {
                            result.setRGB(x, y, underpopulationState.getColour().getRGB());
                            if (simulationContext.getCanvas().getRGB(x, y) != underpopulationState.getColour().getRGB()) {
                                simulationContext.getTimeLeft()[y][x] = 0;
                            }
                            simulationContext.getFuel()[y][x] -= underpopulationState.getFuelCost();
                        }
                    } else if (counter > maxNeighbours && !ignoreOverpopulation) {
                        if (simulationContext.getFuel()[y][x] >= overpopulationState.getFuelCost()) {
                            result.setRGB(x, y, overpopulationState.getColour().getRGB());
                            if (simulationContext.getCanvas().getRGB(x, y) != overpopulationState.getColour().getRGB()) {
                                simulationContext.getTimeLeft()[y][x] = 0;
                            }
                            simulationContext.getFuel()[y][x] -= overpopulationState.getFuelCost();
                        }
                    }
                }
            }
            simulationContext.setCanvas(result);
            canvas = result;
            return canvas;
        }
        else {
            return canvas;
        }
    }

    @Override
    public String toString() {
        return "ImmediateNeighbours{" +
                "minNeighbours=" + minNeighbours +
                ", maxNeighbours=" + maxNeighbours +
                ", currentState=" + currentState +
                ", underpopulationState=" + underpopulationState +
                ", inBoundState=" + inBoundState +
                ", overpopulationState=" + overpopulationState +
                ", ignoreUnderpopulation=" + ignoreUnderpopulation +
                ", ignoreOverpopulation=" + ignoreOverpopulation +
                ", probability=" + probability +
                '}';
    }
}
