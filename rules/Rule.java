package rules;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Rule {
    protected String ruleType;
    protected double probability;
    protected BufferedImage canvas;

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

    public BufferedImage applyRule() {
        return canvas;
    }
}
