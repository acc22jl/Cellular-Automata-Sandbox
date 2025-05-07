package forms;
import rules.*;

import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class MainForm extends JFrame {
    private JPanel contentPane;
    private JTabbedPane tabbedPane1;
    private JPanel drawingPanel;

    private JTextField setupProbabilityField;
    private JButton randomiseButton;

    private JComboBox addRuleStateComboBox;
    private JComboBox ruleTypeComboBox;
    private JButton addRuleButton;

    private JCheckBox ignoreUnderpopulationCheckBox;
    private JCheckBox ignoreOverpopulationCheckBox;
    private JComboBox underpopulationStateComboBox;
    private JLabel stateForUnderpopulationLabel;
    private JTextField minNeighbourField1;
    private JTextField maxNeighbourField1;
    private JTextField probabilityField1;
    private JLabel minimumNeighboursLabel;
    private JLabel maximumNeighboursLabel;
    private JLabel ruleProbabilityLabel1;
    private JComboBox inBoundsStateComboBox;
    private JComboBox overpopulationStateComboBox;
    private JLabel stateForInBoundsLabel;
    private JLabel stateForOverpopulationLabel;

    private JComboBox childStateComboBox;
    private JLabel childStateLabel;
    private JTextField cellToDivProbabilityField1;
    private JTextField cellDivProbabilityField1;
    private JLabel divisionProbabilityLabel;
    private JLabel ruleProbabilityLabel2;

    private JComboBox timeLimitChildStateComboBox;
    private JLabel stateToDecayIntoLabel;
    private JTextField cellLifeSpanField1;
    private JLabel cellLifespanLabel;

    private JTextField fuelReplenishRateTextField;
    private JLabel fuelReplenishRateLabel;

    private JButton simStepButton1;

    private JTextField stateNameField;
    private JTextField redField;
    private JTextField greenField;
    private JTextField blueField;
    private JTextField stateFuelCostTextField;
    private JButton addStateButton;

    private JComboBox randomiseSetupStates;
    private JCheckBox keepExistingCellsCheckBox;

    private JComboBox editStateComboBox;
    private JTextField editStateNameTextField;
    private JTextField editStateRedTextField;
    private JTextField editStateGreenTextField;
    private JTextField editStateBlueTextField;
    private JTextField editStateFuelTextField;
    private JButton editStateButton;

    private JTextArea rulesListTextArea;
    private JComboBox drawingStateComboBox;
    private JTextField ovalWidthTextField;
    private JTextField ovalHeightTextField;
    private JButton drawingToolSubmitButton;

    private JComboBox removeRuleStateComboBox;
    private JComboBox ruleNumberComboBox;
    private JButton removeRuleButton;

    private JTextField simWidthTextField;
    private JTextField simHeightTextField;
    private JButton submitSimSizeButton;

    private int[][] timeLeft;
    private ArrayList<State> states;
    private SimulationContext simulationContext;

    private int drawingWidth;
    private int drawingHeight;
    private State drawingState;

    private int scaleHeight;
    private int scaleWidth;
    private AffineTransform scaleDownTransform;
    private AffineTransform scaleUpTransform;

    public MainForm() {
        setTitle("Main Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        setLocationRelativeTo(null);
        setBounds(0, 0, 200, 200);

        states = new ArrayList<>();

        State white = new State("White", Color.WHITE, 0);
        State black = new State("Black", Color.BLACK, 0);

        states.add(white);
        states.add(black);

        BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
        drawingWidth = 4;
        drawingHeight = 4;
        drawingState = states.get(1);

        simulationContext = new SimulationContext(canvas, canvas.getWidth(), canvas.getHeight());

        randomiseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double probability = Double.parseDouble(setupProbabilityField.getText());
                ((DrawingPanel) drawingPanel).setCanvas(randomiseSetup(probability));
            }
        });

        addRuleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addRule();
                fillRulesListText();
                populateRemoveRuleIndex();
            }
        });

        simStepButton1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                BufferedImage result = ((DrawingPanel) drawingPanel).getCanvas();
                BufferedImage canvas;
                for (State state : states) {
                    canvas = result;
                    result = state.applyState(canvas);
                }
                ((DrawingPanel) drawingPanel).setCanvas(result);
            }
        });

        addStateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String stateName = stateNameField.getText();
                int r = Integer.parseInt(redField.getText());
                if (r > 255) {r = 255;}
                int g = Integer.parseInt(greenField.getText());
                if (g > 255) {g = 255;}
                int b = Integer.parseInt(blueField.getText());
                if (b > 255) {b = 255;}
                double fuelCost = Double.parseDouble(stateFuelCostTextField.getText());
                State state = new State(stateName, new Color(r, g, b), fuelCost);
                states.add(state);
                populateStateComboBoxes();
                fillRulesListText();
            }
        });

        ruleTypeComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Immediate Neighbours")) {
                    ignoreUnderpopulationCheckBox.setVisible(true);
                    ignoreOverpopulationCheckBox.setVisible(true);
                    underpopulationStateComboBox.setVisible(true);
                    stateForUnderpopulationLabel.setVisible(true);
                    inBoundsStateComboBox.setVisible(true);
                    stateForInBoundsLabel.setVisible(true);
                    overpopulationStateComboBox.setVisible(true);
                    stateForOverpopulationLabel.setVisible(true);
                    minNeighbourField1.setVisible(true);
                    minimumNeighboursLabel.setVisible(true);
                    maxNeighbourField1.setVisible(true);
                    maximumNeighboursLabel.setVisible(true);
                    probabilityField1.setVisible(true);
                    ruleProbabilityLabel1.setVisible(true);

                    childStateComboBox.setVisible(false);
                    childStateLabel.setVisible(false);
                    cellToDivProbabilityField1.setVisible(false);
                    divisionProbabilityLabel.setVisible(false);
                    cellDivProbabilityField1.setVisible(false);
                    ruleProbabilityLabel2.setVisible(false);

                    timeLimitChildStateComboBox.setVisible(false);
                    stateToDecayIntoLabel.setVisible(false);
                    cellLifeSpanField1.setVisible(false);
                    cellLifespanLabel.setVisible(false);

                    fuelReplenishRateTextField.setVisible(false);
                    fuelReplenishRateLabel.setVisible(false);
                    pack();
                }
                else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Cell Division")) {
                    ignoreUnderpopulationCheckBox.setVisible(false);
                    ignoreOverpopulationCheckBox.setVisible(false);
                    underpopulationStateComboBox.setVisible(false);
                    stateForUnderpopulationLabel.setVisible(false);
                    inBoundsStateComboBox.setVisible(false);
                    stateForInBoundsLabel.setVisible(false);
                    overpopulationStateComboBox.setVisible(false);
                    stateForOverpopulationLabel.setVisible(false);
                    minNeighbourField1.setVisible(false);
                    minimumNeighboursLabel.setVisible(false);
                    maxNeighbourField1.setVisible(false);
                    maximumNeighboursLabel.setVisible(false);
                    probabilityField1.setVisible(false);
                    ruleProbabilityLabel1.setVisible(false);

                    childStateComboBox.setVisible(true);
                    childStateLabel.setVisible(true);
                    cellToDivProbabilityField1.setVisible(true);
                    divisionProbabilityLabel.setVisible(true);
                    cellDivProbabilityField1.setVisible(true);
                    ruleProbabilityLabel2.setVisible(true);

                    timeLimitChildStateComboBox.setVisible(false);
                    stateToDecayIntoLabel.setVisible(false);
                    cellLifeSpanField1.setVisible(false);
                    cellLifespanLabel.setVisible(false);

                    fuelReplenishRateTextField.setVisible(false);
                    fuelReplenishRateLabel.setVisible(false);
                    pack();
                }
                else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Cell Time Limit")) {
                    ignoreUnderpopulationCheckBox.setVisible(false);
                    ignoreOverpopulationCheckBox.setVisible(false);
                    underpopulationStateComboBox.setVisible(false);
                    stateForUnderpopulationLabel.setVisible(false);
                    inBoundsStateComboBox.setVisible(false);
                    stateForInBoundsLabel.setVisible(false);
                    overpopulationStateComboBox.setVisible(false);
                    stateForOverpopulationLabel.setVisible(false);
                    minNeighbourField1.setVisible(false);
                    minimumNeighboursLabel.setVisible(false);
                    maxNeighbourField1.setVisible(false);
                    maximumNeighboursLabel.setVisible(false);
                    probabilityField1.setVisible(false);
                    ruleProbabilityLabel1.setVisible(false);

                    childStateComboBox.setVisible(false);
                    childStateLabel.setVisible(false);
                    cellToDivProbabilityField1.setVisible(false);
                    divisionProbabilityLabel.setVisible(false);
                    cellDivProbabilityField1.setVisible(false);
                    ruleProbabilityLabel2.setVisible(false);

                    timeLimitChildStateComboBox.setVisible(true);
                    stateToDecayIntoLabel.setVisible(true);
                    cellLifeSpanField1.setVisible(true);
                    cellLifespanLabel.setVisible(true);

                    fuelReplenishRateTextField.setVisible(false);
                    fuelReplenishRateLabel.setVisible(false);
                    pack();
                }
                else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Fuel Replenish")) {
                    ignoreUnderpopulationCheckBox.setVisible(false);
                    ignoreOverpopulationCheckBox.setVisible(false);
                    underpopulationStateComboBox.setVisible(false);
                    stateForUnderpopulationLabel.setVisible(false);
                    inBoundsStateComboBox.setVisible(false);
                    stateForInBoundsLabel.setVisible(false);
                    overpopulationStateComboBox.setVisible(false);
                    stateForOverpopulationLabel.setVisible(false);
                    minNeighbourField1.setVisible(false);
                    minimumNeighboursLabel.setVisible(false);
                    maxNeighbourField1.setVisible(false);
                    maximumNeighboursLabel.setVisible(false);
                    probabilityField1.setVisible(false);
                    ruleProbabilityLabel1.setVisible(false);

                    childStateComboBox.setVisible(false);
                    childStateLabel.setVisible(false);
                    cellToDivProbabilityField1.setVisible(false);
                    divisionProbabilityLabel.setVisible(false);
                    cellDivProbabilityField1.setVisible(false);
                    ruleProbabilityLabel2.setVisible(false);

                    timeLimitChildStateComboBox.setVisible(false);
                    stateToDecayIntoLabel.setVisible(false);
                    cellLifeSpanField1.setVisible(false);
                    cellLifespanLabel.setVisible(false);

                    fuelReplenishRateTextField.setVisible(true);
                    fuelReplenishRateLabel.setVisible(true);
                    pack();
                }
            }
        });

        editStateComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                State state = (State) editStateComboBox.getSelectedItem();
                if (state != null) {
                    fillEditStateFields(state);
                }
            }
        });

        editStateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int index = editStateComboBox.getSelectedIndex();
                State state = (State) editStateComboBox.getSelectedItem();
                String name = editStateNameTextField.getText();
                int red = Integer.parseInt(editStateRedTextField.getText());
                int green = Integer.parseInt(editStateGreenTextField.getText());
                int blue = Integer.parseInt(editStateBlueTextField.getText());
                Color colour = new Color(red, green, blue);
                double fuel = Double.parseDouble(editStateFuelTextField.getText());

                BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
                for (int x = 0; x < canvas.getWidth(); x++) {
                    for (int y = 0; y < canvas.getHeight(); y++) {
                        if (canvas.getRGB(x, y) == state.getColour().getRGB()) {
                            canvas.setRGB(x, y, colour.getRGB());
                        }
                    }
                }
                ((DrawingPanel) drawingPanel).setCanvas(canvas);

                state.setName(name);
                state.setColour(colour);
                state.setFuelCost(fuel);
                populateStateComboBoxes();
                editStateComboBox.setSelectedIndex(index);
                fillRulesListText();
            }
        });

        drawingToolSubmitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                drawingState = (State) drawingStateComboBox.getSelectedItem();
                drawingWidth = Integer.parseInt(ovalWidthTextField.getText());
                drawingHeight = Integer.parseInt(ovalHeightTextField.getText());
                ((DrawingPanel) drawingPanel).getCanvasGraphics().setColor(drawingState.getColour());
            }
        });

        removeRuleStateComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                populateRemoveRuleIndex();
            }
        });

        removeRuleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                State state = (State) removeRuleStateComboBox.getSelectedItem();
                int index = (int) ruleNumberComboBox.getSelectedItem();
                state.removeRule(index-1);
                fillRulesListText();
                populateRemoveRuleIndex();
            }
        });

        submitSimSizeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                scaleWidth = Integer.parseInt(simWidthTextField.getText());
                scaleHeight = Integer.parseInt(simHeightTextField.getText());

                if (scaleWidth > 800) {
                    scaleWidth = 800;
                }
                if (scaleHeight > 600) {
                    scaleHeight = 600;
                }

                double scaleX = (double) scaleWidth / 800;
                double scaleY = (double) scaleHeight / 600;

                scaleDownTransform = new AffineTransform();
                scaleDownTransform.scale(scaleX, scaleY);

                scaleUpTransform = new AffineTransform();
                scaleUpTransform.scale(1/scaleX, 1/scaleY);

                BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
                simulationContext = new SimulationContext(canvas, canvas.getWidth(), canvas.getHeight());
                for (State state : states) {
                    for (Rule rule : state.getRules()) {
                        rule.setSimulationContext(simulationContext);
                    }
                }
            }
        });

        populateStateComboBoxes();
        setupUI();
        pack();
    }

    private void populateRemoveRuleIndex() {
        ruleNumberComboBox.removeAllItems();
        State state = (State) removeRuleStateComboBox.getSelectedItem();
        if (state != null) {
            for (int x = 0; x < state.getRules().size(); x++) {
                ruleNumberComboBox.addItem(x + 1);
            }
        }
    }
    private void setupUI() {
            ignoreUnderpopulationCheckBox.setVisible(true);
            ignoreOverpopulationCheckBox.setVisible(true);
            underpopulationStateComboBox.setVisible(true);
            stateForUnderpopulationLabel.setVisible(true);
            inBoundsStateComboBox.setVisible(true);
            stateForInBoundsLabel.setVisible(true);
            overpopulationStateComboBox.setVisible(true);
            stateForOverpopulationLabel.setVisible(true);
            minNeighbourField1.setVisible(true);
            minimumNeighboursLabel.setVisible(true);
            maxNeighbourField1.setVisible(true);
            maximumNeighboursLabel.setVisible(true);
            probabilityField1.setVisible(true);
            ruleProbabilityLabel1.setVisible(true);

            childStateComboBox.setVisible(false);
            childStateLabel.setVisible(false);
            cellToDivProbabilityField1.setVisible(false);
            divisionProbabilityLabel.setVisible(false);
            cellDivProbabilityField1.setVisible(false);
            ruleProbabilityLabel2.setVisible(false);

            timeLimitChildStateComboBox.setVisible(false);
            stateToDecayIntoLabel.setVisible(false);
            cellLifeSpanField1.setVisible(false);
            cellLifespanLabel.setVisible(false);

            fuelReplenishRateTextField.setVisible(true);
            fuelReplenishRateLabel.setVisible(true);
            pack();

            ruleTypeComboBox.addItem("Immediate Neighbours");
            ruleTypeComboBox.addItem("Cell Division");
            ruleTypeComboBox.addItem("Cell Time Limit");
            ruleTypeComboBox.addItem("Fuel Replenish");
            ruleTypeComboBox.setSelectedIndex(0);
            ignoreUnderpopulationCheckBox.setSelected(true);
            ignoreOverpopulationCheckBox.setSelected(true);

            State state = (State) editStateComboBox.getSelectedItem();
            fillEditStateFields(state);
            fillRulesListText();

            drawingStateComboBox.setSelectedIndex(1);

    }

    private void fillRulesListText() {
        rulesListTextArea.setText("");
        for (int x = 0;  x <states.size(); x++) {
            rulesListTextArea.append(states.get(x).getName() + "\n");
            for (int y = 0; y < states.get(x).getRules().size(); y++ ) {
                Rule rule = states.get(x).getRule(y);
                rulesListTextArea.append(y+1 + ". " + String.valueOf(rule) + "\n");
            }
            rulesListTextArea.append("\n");
        }
    }

    private void fillEditStateFields(State state) {
        editStateNameTextField.setText(state.getName());
        editStateRedTextField.setText(String.valueOf(state.getColour().getRed()));
        editStateGreenTextField.setText(String.valueOf(state.getColour().getGreen()));
        editStateBlueTextField.setText(String.valueOf(state.getColour().getBlue()));
        editStateFuelTextField.setText(String.valueOf(state.getFuelCost()));
    }

    private void populateStateComboBoxes() {
        addRuleStateComboBox.removeAllItems();
        randomiseSetupStates.removeAllItems();
        underpopulationStateComboBox.removeAllItems();
        inBoundsStateComboBox.removeAllItems();
        overpopulationStateComboBox.removeAllItems();
        childStateComboBox.removeAllItems();
        timeLimitChildStateComboBox.removeAllItems();
        editStateComboBox.removeAllItems();
        drawingStateComboBox.removeAllItems();
        removeRuleStateComboBox.removeAllItems();
        for (State state: states) {
            addRuleStateComboBox.addItem(state);
            randomiseSetupStates.addItem(state);
            underpopulationStateComboBox.addItem(state);
            inBoundsStateComboBox.addItem(state);
            overpopulationStateComboBox.addItem(state);
            childStateComboBox.addItem(state);
            timeLimitChildStateComboBox.addItem(state);
            editStateComboBox.addItem(state);
            drawingStateComboBox.addItem(state);
            removeRuleStateComboBox.addItem(state);
        }
    }

    private void addRule() {
        State state = (State) addRuleStateComboBox.getSelectedItem();
        if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Immediate Neighbours")) {
            int minNeighbours = Integer.parseInt(minNeighbourField1.getText());
            int maxNeighbours = Integer.parseInt(maxNeighbourField1.getText());
            BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
            double probability = Double.parseDouble(probabilityField1.getText());
            State underpopulation = (State) underpopulationStateComboBox.getSelectedItem();
            State inbound = (State) inBoundsStateComboBox.getSelectedItem();
            State overpopulation = (State) overpopulationStateComboBox.getSelectedItem();
            boolean ignoreUnderpopulation = ignoreUnderpopulationCheckBox.isSelected();
            boolean ignoreOverpopulation = ignoreOverpopulationCheckBox.isSelected();
            assert state != null;
            state.addRule(new ImmediateNeighbours(canvas, minNeighbours, maxNeighbours, probability,
                    state, underpopulation, inbound, overpopulation, simulationContext, ignoreUnderpopulation, ignoreOverpopulation));
        }
        else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Cell Division")) {
            double cellDivProbability = Double.parseDouble(cellToDivProbabilityField1.getText());
            double probability = Double.parseDouble(cellDivProbabilityField1.getText());
            BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
            State currentState = (State) addRuleStateComboBox.getSelectedItem();
            State childState = (State) childStateComboBox.getSelectedItem();
            assert state != null;
            state.addRule(new CellDivision(canvas, cellDivProbability, probability, currentState, childState, simulationContext));
        }
        else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Cell Time Limit")) {
            int cellLifeSpan = Integer.parseInt(cellLifeSpanField1.getText());
            BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
            State currentState = (State) addRuleStateComboBox.getSelectedItem();
            State childState = (State) timeLimitChildStateComboBox.getSelectedItem();
            assert state != null;
            state.addRule(new CellTimeLimit(canvas, cellLifeSpan, currentState, childState, simulationContext));
            state.getRule(state.rules.size()-1).applyRule();
        }
        else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Fuel Replenish")) {
            double replenishRate = Double.parseDouble(fuelReplenishRateTextField.getText());
            BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
            State currentState = (State) addRuleStateComboBox.getSelectedItem();
            assert state != null;
            state.addRule(new FuelReplenish(canvas, replenishRate, simulationContext, currentState));
        }
    }

    private void createUIComponents() {
        scaleWidth = 800;
        scaleHeight = 600;

        scaleDownTransform = new AffineTransform();
        scaleDownTransform.scale(1, 1);

        scaleUpTransform = new AffineTransform();
        scaleUpTransform.scale(1, 1);

        drawingPanel = new DrawingPanel();
    }

    private BufferedImage randomiseSetup(double probability) {
        Random rand = new Random();
        int width = ((DrawingPanel) drawingPanel).getCanvas().getWidth();
        int height = ((DrawingPanel) drawingPanel).getCanvas().getHeight();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        State state = (State) randomiseSetupStates.getSelectedItem();
        int color = state.getColour().getRGB();
        boolean keepCells = keepExistingCellsCheckBox.isSelected();
        if (keepCells) {
            BufferedImage oldCanvas = ((DrawingPanel) drawingPanel).getCanvas();
            result = oldCanvas;
        }
        else {
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    result.setRGB(x, y, Color.white.getRGB());
                }
            }
        }
        for (int x = 0; x < result.getWidth(); x++) {
            for (int y = 0; y < result.getHeight(); y++) {
                if (rand.nextDouble() < probability) {
                    result.setRGB(x, y, color);
                    simulationContext.getTimeLeft()[y][x] = 0;
                }
            }
        }
        return result;
    }

    //update timings array when drawing new cells with the mouse
    private void drawTimings(BufferedImage canvas) {
        timeLeft = simulationContext.getTimeLeft();
        for (int x=0; x<canvas.getWidth(); x++) {
            for (int y=0; y<canvas.getHeight(); y++) {
                if (canvas.getRGB(x, y) == drawingState.getColour().getRGB()) {
                    if (simulationContext.getCanvas().getRGB(x, y) != drawingState.getColour().getRGB()) {
                        timeLeft[y][x] = 0;
                    }
                }
            }
        }
        simulationContext.setCanvas(((DrawingPanel) drawingPanel).getCanvas());
    }

    public class DrawingPanel extends JPanel implements MouseMotionListener, MouseListener {

        private BufferedImage canvas;
        private Graphics2D canvasGraphics;
        private AffineTransformOp scaleUpOp;
        private AffineTransformOp scaleDownOp;

        DrawingPanel() {
            addMouseMotionListener(this);
            addMouseListener(this);

            canvas = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);
            canvasGraphics = canvas.createGraphics();
            canvasGraphics.setColor(Color.WHITE);
            canvasGraphics.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            canvasGraphics.setColor(Color.BLACK);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(canvas, 0, 0, null);
        }

        public void mouseDragged(MouseEvent e) {
            canvasGraphics.fillOval(e.getX() - drawingWidth/2, e.getY() - drawingHeight/2, drawingWidth, drawingHeight);
            drawTimings(getCanvas());
            repaint();
        }

        public void mouseClicked(MouseEvent e) {
            canvasGraphics.fillOval(e.getX() - drawingWidth/2, e.getY() - drawingHeight/2, drawingWidth, drawingHeight);
            drawTimings(getCanvas());
            repaint();
        }

        private void applyMouseAction(MouseEvent e) {
            double scaleFactorX = 800 / scaleWidth;
            double scaleFactorY = 600 / scaleHeight;

            int mouseX = e.getX();
            int mouseY = e.getY();

            int gridX = (int) (mouseX / scaleFactorX);
            int gridY = (int) (mouseY / scaleFactorY);

            if (gridX >= 0 && gridX < canvas.getWidth() && gridY >= 0 && gridY < canvas.getHeight()) {
                // Update canvas pixel color
                canvas.setRGB(gridX, gridY, drawingState.getColour().getRGB());

                // Optionally reset fuel/time for that pixel in simulation context
                simulationContext.getFuel()[gridY][gridX] = 100;
                simulationContext.getTimeLeft()[gridY][gridX] = 0;

                repaint(); // Trigger re-rendering
            }
        }

        public BufferedImage getCanvas() {
            BufferedImage result = new BufferedImage(scaleWidth, scaleHeight, BufferedImage.TYPE_INT_RGB);
            scaleDownOp = new AffineTransformOp(scaleDownTransform, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
            result = scaleDownOp.filter(canvas, result);
            return result;
        }

        public void setCanvas(BufferedImage canvas) {
            BufferedImage result = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);
            scaleUpOp = new AffineTransformOp(scaleUpTransform, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
            result = scaleUpOp.filter(canvas, result);

            this.canvas = result;
            canvasGraphics = result.createGraphics();
            canvasGraphics.setColor(drawingState.getColour());
            repaint();
        }

        public Graphics2D getCanvasGraphics() {
            return canvasGraphics;
        }
        public void mouseMoved(MouseEvent e) {}
        public void mousePressed(MouseEvent e) {}
        public void mouseReleased(MouseEvent e) {}
        public void mouseEntered(MouseEvent e) {}
        public void mouseExited(MouseEvent e) {}
    }
}
