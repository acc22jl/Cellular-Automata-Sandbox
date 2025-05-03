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
    private double fuelCost;

    //TODO incorporate fuelCost

    public State(String name, Color colour, double fuelCost) {
        this.name = name;
        this.colour = colour;
        this.rules = new ArrayList<>();
        this.fuelCost = fuelCost;
    }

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

    public void removeRule(int index) {
        rules.remove(index);
    }

    public Rule getRule(int index) {
        return rules.get(index);
    }

    public List<Rule> getRules() {
        return rules;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Color getColour() {
        return colour;
    }

    public void setColour(Color colour) {
        this.colour = colour;
    }

    public double getFuelCost() { return fuelCost; }

    public void setFuelCost(double fuelCost) {
        this.fuelCost = fuelCost;
    }

    @Override
    public String toString() {
        return name;
    }
}
