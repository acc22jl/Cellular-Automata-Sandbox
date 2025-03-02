import forms.MainForm;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
           public void run() {
               MainForm mainForm = new MainForm();
               mainForm.setVisible(true);
           }
        });
    }
}
