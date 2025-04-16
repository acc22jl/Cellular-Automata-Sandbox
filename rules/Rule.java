package rules;

import java.awt.image.BufferedImage;

public class Rule {
    public String ruleType;
    public double probability;
    BufferedImage canvas;

    public BufferedImage getCanvas() {
        return canvas;
    }

    public BufferedImage applyRule() {
        return canvas;
    }
}
