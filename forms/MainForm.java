package forms;
import javax.swing.*;

public class MainForm extends javax.swing.JFrame {
    private JPanel contentPane;
    private JTabbedPane tabbedPane1;
    private JList list1;

    public MainForm() {
        setTitle("Main Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(contentPane);
        setLocationRelativeTo(null);
        pack();
        setVisible(true);
    }
}
