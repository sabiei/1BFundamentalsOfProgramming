package Activity5_6;

import javax.swing.JOptionPane;

public class Activity6 {
    public static void main(String[] args) {
        String name = "";

        // Input dialog - shows a textfield and an OK button
        name = JOptionPane.showInputDialog("Please enter your name");

        // Build the welcome message
        String msg = "Hello " + name + "!";

        // Message dialog - shows a message and an OK button
        JOptionPane.showMessageDialog(null, msg);
    }
}
