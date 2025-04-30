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
    SimulationContext simulationContext;

    public ImmediateNeighbours(BufferedImage canvas, int minNeighbours) {
        this.canvas = canvas;
        this.minNeighbours = minNeighbours;
        maxNeighbours = 8;
        ruleType = "ImmediateNeighbours";
    }

    public ImmediateNeighbours(BufferedImage canvas, int minNeighbours, int maxNeighbours, double probability, State currentState,
                                State underpopulationState, State inBoundState, State overpopulationState, SimulationContext simulationContext) {
        this.canvas = canvas;
        this.minNeighbours = minNeighbours;
        this.maxNeighbours = maxNeighbours;
        this.probability = probability;
        this.currentState = currentState;
        this.underpopulationState = underpopulationState;
        this.inBoundState = inBoundState;
        this.overpopulationState = overpopulationState;
        this.simulationContext = simulationContext;
        ruleType = "ImmediateNeighbours";
    }

    @Override public BufferedImage applyRule() {
        BufferedImage result = new BufferedImage(canvas.getWidth(), canvas.getHeight(), BufferedImage.TYPE_INT_RGB);
        Random rand = new Random();
        if (rand.nextDouble() < probability) {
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
                        result.setRGB(x, y, inBoundState.getColour().getRGB());
                        if (simulationContext.getCanvas().getRGB(x, y) != inBoundState.getColour().getRGB()) {
                            simulationContext.getTimeLeft()[y][x] = 0;
                        }
                    } else if (counter < minNeighbours) {
                        result.setRGB(x, y, underpopulationState.getColour().getRGB());
                        if (simulationContext.getCanvas().getRGB(x, y) != underpopulationState.getColour().getRGB()) {
                            simulationContext.getTimeLeft()[y][x] = 0;
                        }
                    } else {
                        result.setRGB(x, y, overpopulationState.getColour().getRGB());
                        if (simulationContext.getCanvas().getRGB(x, y) != overpopulationState.getColour().getRGB()) {
                            simulationContext.getTimeLeft()[y][x] = 0;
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
        return("ImmediateNeighbours, " + minNeighbours + ", " + maxNeighbours + ", " + probability);
    }
}
