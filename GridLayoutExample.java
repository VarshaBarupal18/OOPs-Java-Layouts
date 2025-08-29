import javax.swing.*;
import java.awt.*;

public class GridLayoutExample {
    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("GridLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        // Set GridLayout with 3 rows, 2 columns, and 5px gaps
        frame.setLayout(new GridLayout(3, 2, 5, 5));

        // Add buttons to the frame
        for (int i = 1; i <= 6; i++) {
            frame.add(new JButton("Button " + i));
        }

        // Display the frame
        frame.setVisible(true);
    }
}
