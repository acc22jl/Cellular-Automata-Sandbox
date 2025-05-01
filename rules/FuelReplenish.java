package rules;

import java.awt.image.BufferedImage;

//TODO potentially add a checkbox to change if fuel is too low
public class FuelReplenish extends Rule {

    private double replenishRate;
    private SimulationContext simulationContext;

    public FuelReplenish(BufferedImage canvas, double replenishRate, SimulationContext simulationContext) {
        this.canvas = canvas;
        this.replenishRate = replenishRate;
        this.simulationContext = simulationContext;
        ruleType = "rules.FuelReplenish";
    }

    @Override
    public BufferedImage applyRule() {
        double[][] fuel = simulationContext.getFuel();
        for (int x = 0; x < canvas.getWidth(); x++) {
            for (int y = 0; y < canvas.getHeight(); y++) {
                fuel[y][x] += replenishRate;
                if (fuel[y][x] > 100) {
                    fuel[y][x] = 100;
                }
                else if (fuel[y][x] < 0) {
                    fuel[y][x] = 0;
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
