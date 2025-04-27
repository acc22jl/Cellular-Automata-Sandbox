package forms;
import rules.*;

import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class MainForm extends JFrame {
    private JPanel contentPane;
    private JTabbedPane tabbedPane1;
    private JScrollPane listScrollPane;
    private JPanel drawingPanel;

    private JTextField setupProbabilityField;
    private JButton randomiseButton;

    private JTextField timeLimitField;

    private JTextField fuelCostField;
    private JTextField fuelReplenishField;

    private JTable ruleTable;

    private JComboBox addRuleStateComboBox;
    private JLabel addRuleStateLabel;
    private JComboBox ruleTypeComboBox;
    private JButton addRuleButton;

    private JComboBox underpopulationStateComboBox;
    private JLabel stateForUnderpopulationLabel;
    private JTextField minNeighbourField1;
    private JTextField maxNeighbourField1;
    private JTextField probabilityField1;
    private JLabel minimumNeighboursLabel;
    private JLabel maximumNeighboursLabel;
    private JLabel ruleProbabilityLabel1;

    private JTextField cellToDivProbabilityField1;
    private JTextField cellDivProbabilityField1;
    private JLabel divisionProbabilityLabel;
    private JLabel ruleProbabilityLabel2;

    private JTextField cellLifeSpanField1;
    private JLabel cellLifespanLabel;

    private JButton simStepButton1;

    private JTextField stateNameField;
    private JTextField redField;
    private JTextField greenField;
    private JTextField blueField;
    private JButton addStateButton;

    private JComboBox randomiseSetupStates;
    private JCheckBox keepExistingCellsCheckBox;
    private JComboBox inBoundsStateComboBox;
    private JComboBox overpopulationStateComboBox;
    private JLabel stateForInBoundsLabel;
    private JLabel stateForOverpopulationLabel;


    private int[][] timeLeft;
    private int[][] fuel;
    private ArrayList<State> states;


    public MainForm() {
        setTitle("Main Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        setLocationRelativeTo(null);
        setBounds(0, 0, 200, 200);

        createTimesArray();
        createFuelArray();

        states = new ArrayList<>();

        State black = new State("Black", Color.BLACK);
        State white = new State("White", Color.WHITE);

        states.add(black);
        states.add(white);


        randomiseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double probability = Double.parseDouble(setupProbabilityField.getText());
                ((DrawingPanel) drawingPanel).setCanvas(randomiseSetup(probability));
            }
        });

        addRuleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addRule();
                System.out.println(states.get(0).getRule(0));
                System.out.println(states.get(0).rules);
                BufferedImage current = ((DrawingPanel) drawingPanel).getCanvas();
                ((DrawingPanel) drawingPanel).setCanvas(states.get(0).applyState(current));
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
                State state = new State(stateName, new Color(r, g, b));
                states.add(state);
                populateStateComboBoxes();
            }
        });

        ruleTypeComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Immediate Neighbours")) {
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

                    cellToDivProbabilityField1.setVisible(false);
                    divisionProbabilityLabel.setVisible(false);
                    cellDivProbabilityField1.setVisible(false);
                    ruleProbabilityLabel2.setVisible(false);

                    cellLifeSpanField1.setVisible(false);
                    cellLifespanLabel.setVisible(false);
                    pack();
                }
                else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Cell Division")) {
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

                    cellToDivProbabilityField1.setVisible(true);
                    divisionProbabilityLabel.setVisible(true);
                    cellDivProbabilityField1.setVisible(true);
                    ruleProbabilityLabel2.setVisible(true);

                    cellLifeSpanField1.setVisible(false);
                    cellLifespanLabel.setVisible(false);
                    pack();
                }
                else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Cell Time Limit")) {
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

                    cellToDivProbabilityField1.setVisible(false);
                    divisionProbabilityLabel.setVisible(false);
                    cellDivProbabilityField1.setVisible(false);
                    ruleProbabilityLabel2.setVisible(false);

                    cellLifeSpanField1.setVisible(true);
                    cellLifespanLabel.setVisible(true);
                    pack();
                }
            }
        });
        setupUI();
        populateStateComboBoxes();
        pack();
    }

    private void setupUI() {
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

            cellToDivProbabilityField1.setVisible(false);
            divisionProbabilityLabel.setVisible(false);
            cellDivProbabilityField1.setVisible(false);
            ruleProbabilityLabel2.setVisible(false);

            cellLifeSpanField1.setVisible(false);
            cellLifespanLabel.setVisible(false);
            pack();

            ruleTypeComboBox.addItem("Immediate Neighbours");
            ruleTypeComboBox.addItem("Cell Division");
            ruleTypeComboBox.addItem("Cell Time Limit");
            ruleTypeComboBox.setSelectedIndex(0);
    }

    private void populateStateComboBoxes() {
        addRuleStateComboBox.removeAllItems();
        randomiseSetupStates.removeAllItems();
        underpopulationStateComboBox.removeAllItems();
        inBoundsStateComboBox.removeAllItems();
        overpopulationStateComboBox.removeAllItems();
        for (State state: states) {
            addRuleStateComboBox.addItem(state);
            randomiseSetupStates.addItem(state);
            underpopulationStateComboBox.addItem(state);
            inBoundsStateComboBox.addItem(state);
            overpopulationStateComboBox.addItem(state);
        }
    }

    //TODO generalise it for different states and colours
    //TODO make it so probabiilty matters in each of the classes
    private void addRule() {
        if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Immediate Neighbours")) {
            int minNeighbours = Integer.parseInt(minNeighbourField1.getText());
            int maxNeighbours = Integer.parseInt(maxNeighbourField1.getText());
            BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
            double probability = Double.parseDouble(probabilityField1.getText());
            State underpopulation = (State) underpopulationStateComboBox.getSelectedItem();
            State inbound = (State) inBoundsStateComboBox.getSelectedItem();
            State overpopulation = (State) overpopulationStateComboBox.getSelectedItem();
            states.get(0).addRule(new ImmediateNeighbours(canvas, minNeighbours, maxNeighbours,
                    probability, underpopulation, inbound, overpopulation));
        }
        else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Cell Division")) {
            double cellDivProbability = Double.parseDouble(cellToDivProbabilityField1.getText());
            double probability = Double.parseDouble(cellDivProbabilityField1.getText());
            BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
            states.get(0).addRule(new CellDivision(canvas, cellDivProbability,probability));
        }
        else if (Objects.equals(ruleTypeComboBox.getSelectedItem(), "Cell Time Limit")) {
            int cellLifeSpan = Integer.parseInt(cellLifeSpanField1.getText());
            BufferedImage canvas = ((DrawingPanel) drawingPanel).getCanvas();
            createTimesArray();
            states.get(0).addRule(new CellTimeLimit(canvas, cellLifeSpan, timeLeft));
        }

    }

    private void createTimesArray() {
        int height = ((DrawingPanel) drawingPanel).getCanvas().getHeight();
        int width = ((DrawingPanel) drawingPanel).getCanvas().getWidth();
        timeLeft = new int[height][width];
    }

    private void createFuelArray() {
        int height = ((DrawingPanel) drawingPanel).getCanvas().getHeight();
        int width = ((DrawingPanel) drawingPanel).getCanvas().getWidth();
        fuel = new int[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                fuel[i][j] = 100;
            }
        }
    }

    private void createUIComponents() {
        drawingPanel = new DrawingPanel();
    }

    private BufferedImage randomiseSetup(double probability) {
        Random rand = new Random();
        int width = ((DrawingPanel) drawingPanel).getCanvas().getWidth();
        int height = ((DrawingPanel) drawingPanel).getCanvas().getHeight();
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        State state = (State) randomiseSetupStates.getSelectedItem();
        int color = state.getColour().getRGB();
        for (int x = 0; x < result.getWidth(); x++) {
            for (int y = 0; y < result.getHeight(); y++) {
                if (rand.nextDouble() < probability) {
                    result.setRGB(x, y, color);
                }
                else {
                    if (keepExistingCellsCheckBox.isSelected()) {
                        result.setRGB(x, y, ((DrawingPanel) drawingPanel).getCanvas().getRGB(x,y));
                    }
                    else {
                        result.setRGB(x, y, Color.WHITE.getRGB());
                    }

                }
            }
        }
        return result;
    }

    private BufferedImage checkTimeout(BufferedImage canvas) {
        for (int x=0; x<canvas.getWidth(); x++) {
            for (int y=0; y<canvas.getHeight(); y++) {
                if (canvas.getRGB(x, y) == Color.BLACK.getRGB()) {
                    if (timeLeft[y][x] == 0) {
                        timeLeft[y][x] = Integer.parseInt(timeLimitField.getText());
                    }
                    else if (timeLeft[y][x] == 1) {
                        timeLeft[y][x]--;
                        canvas.setRGB(x, y, Color.WHITE.getRGB());
                    }
                    else {
                        timeLeft[y][x]--;
                    }
                }
            }
        }
        return canvas;
    }

    //update timings array when drawing new cells with the mouse
    private void drawTimings(BufferedImage canvas) {
        for (int x=0; x<canvas.getWidth(); x++) {
            for (int y=0; y<canvas.getHeight(); y++) {
                if (canvas.getRGB(x, y) == Color.BLACK.getRGB()) {
                    if (timeLeft[y][x] == 0) {
                        timeLeft[y][x] = Integer.parseInt(timeLimitField.getText());
                    }
                }
            }
        }
    }

    //TODO Create an option for cells to give back to the fuel amount after death
    // "returning nutrients" like system 

    //Function should only be applied after checkTime has been applied
    private BufferedImage checkFuel(BufferedImage canvas) {
        for (int x=0; x<canvas.getWidth(); x++) {
            for (int y=0; y<canvas.getHeight(); y++) {
                if (canvas.getRGB(x, y) == Color.WHITE.getRGB()) {
                    fuel[y][x] += Integer.parseInt(fuelReplenishField.getText());
                    if (fuel[y][x] > 100) {
                        fuel[y][x] = 100;
                    }
                }
                if (canvas.getRGB(x, y) == Color.BLACK.getRGB()) {
                    if (timeLeft[y][x] == Integer.parseInt(timeLimitField.getText()) && fuel[y][x] < Integer.parseInt(fuelCostField.getText())) {
                        canvas.setRGB(x, y, Color.WHITE.getRGB());
                        timeLeft[y][x] = 0;
                    }
                    else if (timeLeft[y][x] == Integer.parseInt(timeLimitField.getText())) {
                        fuel[y][x] -= Integer.parseInt(fuelCostField.getText());
                    }
                }
            }
        }
        return canvas;
    }

    //TODO adapt drawing tools to account for rules mid way through simulations
    // NOTHING CURRENTLY BUT ISSUES COULD ARISE SO COMMENT IS LEFT FOR THE SAKE OF FUTURE DEBUGGING

    public class DrawingPanel extends JPanel implements MouseMotionListener, MouseListener {

        private BufferedImage canvas;
        private Graphics2D canvasGraphics;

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
            canvasGraphics.fillOval(e.getX(), e.getY(), 4, 4);
            drawTimings(canvas);
            repaint();
        }

        public void mouseClicked(MouseEvent e) {
            canvasGraphics.fillOval(e.getX(), e.getY(), 4, 4);
            drawTimings(canvas);
            repaint();
        }

        public BufferedImage getCanvas() {
            return canvas;
        }

        public void setCanvas(BufferedImage canvas) {
            this.canvas = canvas;
            canvasGraphics = canvas.createGraphics();
            canvasGraphics.setColor(Color.BLACK);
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
