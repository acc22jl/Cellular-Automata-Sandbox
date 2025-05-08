package rules;

import java.awt.image.BufferedImage;

public class CellTimeLimit extends Rule {
    private int timeLimit;
    private State currentState;
    private State nextState;

    public CellTimeLimit(int timeLimit, State currentState, State nextState, SimulationContext simulationContext) {
        this.canvas = simulationContext.getCanvas();
        if (timeLimit < 0) {
            this.timeLimit = 0;
        }
        else {
            this.timeLimit = timeLimit;
        }
        this.currentState = currentState;
        this.nextState = nextState;
        this.simulationContext = simulationContext;
        ruleType = "CellTimeLimit";
    }

    public void setTimeLimit(int timeLimit) {
        this.timeLimit = timeLimit;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    public BufferedImage applyRule() {
        int[][] timeLeft = simulationContext.getTimeLeft();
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
