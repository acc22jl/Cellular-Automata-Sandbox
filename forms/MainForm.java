package forms;
import rules.*;

import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class MainForm extends JFrame {
    private JPanel contentPane;
    private JTabbedPane tabbedPane1;
    private JScrollPane listScrollPane;
    private JList list1;
    private JPanel drawingPanel;
    private JButton simStepButton;
    private JTextField minNeighbourField;
    private JTextField maxNeighbourField;

    public MainForm() {
        setTitle("Main Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        setLocationRelativeTo(null);
        setBounds(0, 0, 200, 200);
        setSize(2000, 2000);
        simStepButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //((DrawingPanel) drawingPanel).immediateNeighbours();
                int minNeighbours = Integer.parseInt(minNeighbourField.getText());
                ImmediateNeighbours rule;
                if (maxNeighbourField.getText().isEmpty()) {
                    rule = new ImmediateNeighbours(((DrawingPanel) drawingPanel).getCanvas(), minNeighbours);
                }
                else {
                    int maxNeighbours = Integer.parseInt(maxNeighbourField.getText());
                    rule = new ImmediateNeighbours(((DrawingPanel) drawingPanel).getCanvas(), minNeighbours, maxNeighbours);
                }
                ((DrawingPanel) drawingPanel).setCanvas(rule.applyRule());
            }
        });
        pack();
    }

    private void createUIComponents() {
        drawingPanel = new DrawingPanel();
    }

    public static class DrawingPanel extends JPanel implements MouseMotionListener, MouseListener {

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
            repaint();
        }

        public void mouseMoved(MouseEvent e) {}

        public void mouseClicked(MouseEvent e) {
            canvasGraphics.fillOval(e.getX(), e.getY(), 4, 4);
            repaint();
        }

        public void immediateNeighbours() {
            BufferedImage result = new BufferedImage(800, 600, BufferedImage.TYPE_INT_RGB);
            for (int x = 0; x < canvas.getWidth(); x++) {
                for (int y= 0; y < canvas.getHeight(); y++) {

                    int counter = 0;

                    for (int xoffset = -1; xoffset <= 1; xoffset++) {
                        for (int yoffset = -1; yoffset <= 1; yoffset++) {
                            if (xoffset == 0 && yoffset == 0) {
                                continue;
                            }

                            int xcheck = x + xoffset;
                            int ycheck = y + yoffset;

                            if (xcheck >= 0 && xcheck < canvas.getWidth() && ycheck >= 0 && ycheck < canvas.getHeight()) {
                                if (canvas.getRGB(xcheck, ycheck) == Color.BLACK.getRGB()) {
                                    counter++;
                                }
                            }
                        }
                    }

                    if (counter >= 5) {
                        result.setRGB(x, y, Color.BLACK.getRGB());
                    }
                    else{
                        result.setRGB(x, y, Color.WHITE.getRGB());
                    }
                }
            }

            canvas = result;
            canvasGraphics = canvas.createGraphics();
            canvasGraphics.setColor(Color.BLACK);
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
        public void mousePressed(MouseEvent e) {}
        public void mouseReleased(MouseEvent e) {}
        public void mouseEntered(MouseEvent e) {}
        public void mouseExited(MouseEvent e) {}
    }
}
