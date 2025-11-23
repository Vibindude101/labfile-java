import java.awt.*;
import java.awt.event.*;

public class BgColorChanger extends Frame implements ActionListener {

    Button colorButton;

    public BgColorChanger() {
        // Set Frame properties
        setTitle("Background Color Changer");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setVisible(true);

        colorButton = new Button("Change Background Color");
        add(colorButton);

        colorButton.addActionListener(this);

        // Close frame on window close
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        // Change background color to a random color on button click
        Color randomColor = new Color(
            (int)(Math.random()*255),
            (int)(Math.random()*255),
            (int)(Math.random()*255)
        );
        setBackground(randomColor);
    }

    public static void main(String[] args) {
        new BgColorChanger();
    }
}
