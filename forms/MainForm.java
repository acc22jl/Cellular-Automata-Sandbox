package forms;
import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MainForm extends JFrame {
    private JPanel contentPane;
    private JTabbedPane tabbedPane1;
    private JScrollPane listScrollPane;
    private JList list1;
    private JPanel drawingPanel;

    public MainForm() {
        setTitle("Main Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        setLocationRelativeTo(null);
        setBounds(0, 0, 200, 200);
        setSize(2000, 2000);
        pack();
    }

    private void createUIComponents() {
        drawingPanel = new DrawingPanel();
    }

    public static class DrawingPanel extends JPanel implements MouseMotionListener, MouseListener {

        DrawingPanel() {
            addMouseMotionListener(this);
            addMouseListener(this);

            setLayout(null);
            setVisible(true);
        }

        public void mouseDragged(MouseEvent e) {
            Graphics g = getGraphics();
            g.setColor(Color.blue);
            g.fillOval(e.getX(), e.getY(), 2, 2);
        }

        public void mouseMoved(MouseEvent e) {}

        public void mouseClicked(MouseEvent e) {
            Graphics g = getGraphics();
            g.setColor(Color.blue);
            g.fillOval(e.getX(), e.getY(), 2, 2);
        }

        public void mousePressed(MouseEvent e) {}
        public void mouseReleased(MouseEvent e) {}
        public void mouseEntered(MouseEvent e) {}
        public void mouseExited(MouseEvent e) {}
    }
}
