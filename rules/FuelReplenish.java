package rules;

import java.awt.image.BufferedImage;

public class FuelReplenish extends Rule {

    private double replenishRate;
    private State currentState;

    public FuelReplenish(double replenishRate, SimulationContext simulationContext, State currentState) {
        this.canvas = simulationContext.getCanvas();
        this.replenishRate = replenishRate;
        this.simulationContext = simulationContext;
        this.currentState = currentState;
        ruleType = "rules.FuelReplenish";
    }

    @Override
    public BufferedImage applyRule() {
        double[][] fuel = simulationContext.getFuel();
        for (int x = 0; x < canvas.getWidth(); x++) {
            for (int y = 0; y < canvas.getHeight(); y++) {
                if (canvas.getRGB(x, y) == currentState.getColour().getRGB()) {
                    fuel[y][x] += replenishRate;
                    if (fuel[y][x] > 100) {
                        fuel[y][x] = 100;
                    } else if (fuel[y][x] < 0) {
                        fuel[y][x] = 0;
                    }
                }
            }
        }
        return canvas;
    }

    @Override
    public String toString() {
        return "FuelReplenish{" +
                "replenishRate=" + replenishRate +
                '}';
    }
}
