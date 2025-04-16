package forms;
import rules.*;

import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class MainForm extends JFrame {
    private JPanel contentPane;
    private JTabbedPane tabbedPane1;
    private JScrollPane listScrollPane;
    private JList list1;
    private JPanel drawingPanel;
    private JButton simStepButton;
    private JTextField minNeighbourField;
    private JTextField maxNeighbourField;
    private JTextField probabilityField;
    private JButton cellDivButton;
    private JTextField setupProbabilityField;
    private JButton randomiseButton;
    private JTextField timeLimitField;
    private JTextField fuelCostField;
    private JTextField fuelReplenishField;
    private int[][] timeLeft;
    private int[][] fuel;


    public MainForm() {
        setTitle("Main Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        setLocationRelativeTo(null);
        setBounds(0, 0, 200, 200);
        setSize(2000, 2000);

        createTimesArray();
        createFuelArray();

        simStepButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int minNeighbours = Integer.parseInt(minNeighbourField.getText());
                ImmediateNeighbours rule;
                if (maxNeighbourField.getText().isEmpty()) {
                    rule = new ImmediateNeighbours(((DrawingPanel) drawingPanel).getCanvas(), minNeighbours);
                }
                else {
                    int maxNeighbours = Integer.parseInt(maxNeighbourField.getText());
                    rule = new ImmediateNeighbours(((DrawingPanel) drawingPanel).getCanvas(), minNeighbours, maxNeighbours);
                }
                //checkFuel(checkTimeout(rule.applyRule()));
                ((DrawingPanel) drawingPanel).setCanvas(checkFuel(checkTimeout(rule.applyRule())));
                //((DrawingPanel) drawingPanel).setCanvas(rule.applyRule());
            }
        });

        cellDivButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double divisionProbability = Double.parseDouble(probabilityField.getText());
                CellDivision rule;
                if (0 <= divisionProbability && divisionProbability <= 1) {
                    rule = new CellDivision(((DrawingPanel) drawingPanel).getCanvas(), divisionProbability);
                }
                else {
                    rule = new CellDivision(((DrawingPanel) drawingPanel).getCanvas(), 1);
                }
                ((DrawingPanel) drawingPanel).setCanvas(checkFuel(checkTimeout(rule.applyRule())));
            }
        });

        randomiseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double probability = Double.parseDouble(setupProbabilityField.getText());
                ((DrawingPanel) drawingPanel).setCanvas(randomiseSetup(probability));
            }
        });
        pack();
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
        BufferedImage result = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < result.getWidth(); x++) {
            for (int y = 0; y < result.getHeight(); y++) {
                if (rand.nextDouble() < probability) {
                    result.setRGB(x, y, Color.BLACK.getRGB());
                }
                else {
                    result.setRGB(x, y, Color.WHITE.getRGB());
                }
            }
        }
        return result;
    }

    //TODO incorporate timeout into other rules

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
