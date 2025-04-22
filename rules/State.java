package rules;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class State {

    public List<Rule> rules;
    private String name;
    private Color colour;

    public State(String name, Color colour) {
        this.name = name;
        this.colour = colour;
        this.rules = new ArrayList<>();
    }

    //TODO add empty error exception
    public BufferedImage applyState(BufferedImage currentCanvas) {
        BufferedImage result = currentCanvas;
        if (!rules.isEmpty()) {
            for (Rule rule : rules) {
                rule.canvas = result;
                result = rule.applyRule();
            }
        }
        return result;
    }

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public void removeRule(Rule rule) {
        rules.remove(rule);
    }

    public Rule getRule(int index) {
        return rules.get(index);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColour(Color colour) {
        this.colour = colour;
    }
}
