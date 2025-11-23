import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SumFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Sum Calculator");
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container pane = frame.getContentPane();
        pane.setLayout(new FlowLayout());

        JTextField num1 = new JTextField(10);
        JTextField num2 = new JTextField(10);
        JButton addButton = new JButton("Add");
        JLabel resultLabel = new JLabel("Result:");

        pane.add(new JLabel("Number 1:"));
        pane.add(num1);
        pane.add(new JLabel("Number 2:"));
        pane.add(num2);
        pane.add(addButton);
        pane.add(resultLabel);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int a = Integer.parseInt(num1.getText());
                    int b = Integer.parseInt(num2.getText());
                    int sum = a + b;
                    resultLabel.setText("Result: " + sum);
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Invalid input!");
                }
            }
        });

        frame.setVisible(true);
    }
}
