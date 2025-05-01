package rules;

import java.awt.*;
import java.awt.image.BufferedImage;

//TODO potentially extremely simplify this class to basically only set the time limit
// could simplify the logic to a great extent

public class CellTimeLimit extends Rule {
    private int timeLimit;
    private State currentState;
    private State nextState;
    private SimulationContext context;

    public CellTimeLimit(BufferedImage canvas, int timeLimit, State currentState, State nextState, SimulationContext context) {
        this.canvas = canvas;
        this.timeLimit = timeLimit;
        this.currentState = currentState;
        this.nextState = nextState;
        this.context = context;
        ruleType = "CellTimeLimit";
    }

    public void setTimeLimit(int timeLimit) {
        this.timeLimit = timeLimit;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    public BufferedImage applyRule() {
        int[][] timeLeft = context.getTimeLeft();
        for (int x=0; x<canvas.getWidth(); x++) {
            for (int y=0; y<canvas.getHeight(); y++) {
                if (canvas.getRGB(x, y) == currentState.getColour().getRGB()) {
                    if (timeLeft[y][x] == 0) {
                        timeLeft[y][x] = timeLimit;
                    }
                    else if (timeLeft[y][x] == 1) {
                        timeLeft[y][x]--;
                        canvas.setRGB(x, y, nextState.getColour().getRGB());
                    }
                    else {
                        timeLeft[y][x]--;
                    }
                }
            }
        }
        return canvas;
    }

    @Override
    public String toString() {
        return "CellTimeLimit{" +
                "timeLimit=" + timeLimit +
                ", nextState=" + nextState +
                ", probability=" + probability +
                '}';
    }
}
