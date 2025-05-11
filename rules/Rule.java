package rules;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Rule {
    protected String ruleType;
    protected double probability;
    protected BufferedImage canvas;
    protected SimulationContext simulationContext;

    public BufferedImage applyRule() {
        return canvas;
    }

    public BufferedImage getCanvas() {
        return canvas;
    }

    public void setCanvas(BufferedImage canvas) {
        this.canvas = canvas;
    }

    public void setRuleType(String ruleType) {
        this.ruleType = ruleType;
    }

    public String getRuleType() {
        return ruleType;
    }

    public void setProbability(double probability) {
        this.probability = probability;
    }

    public SimulationContext getSimulationContext() {
        return simulationContext;
    }

    public void setSimulationContext(SimulationContext simulationContext) {
        this.simulationContext = simulationContext;
    }
}
