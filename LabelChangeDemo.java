import javax.swing.*;
import java.awt.event.*;

public class LabelChangeDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Label Change Event Demo");
        JLabel label = new JLabel("Initial Text");
        JButton button = new JButton("Click Me!");

        // Set positions (no layout manager for simple demo)
        label.setBounds(50, 50, 200, 30);
        button.setBounds(50, 100, 120, 30);

        // Add ActionListener to button
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Text changed after button click!");
            }
        });

        frame.add(label);
        frame.add(button);

        frame.setSize(300, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
