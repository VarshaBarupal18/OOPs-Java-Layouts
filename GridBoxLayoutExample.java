import javax.swing.*;
import java.awt.*;

public class GridBoxLayoutExample {
    public static void main(String[] args) {
        // Create a new JFrame
        JFrame frame = new JFrame("Grid Box Layout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        // Set GridLayout with 2 rows and 2 columns
        frame.setLayout(new GridLayout(2, 2, 10, 10)); // 2 rows, 2 columns, 10px gaps

        // Add buttons to the grid
        frame.add(new JButton("Button 1"));
        frame.add(new JButton("Button 2"));
        frame.add(new JButton("Button 3"));
        frame.add(new JButton("Button 4"));

        // Make the frame visible
        frame.setVisible(true);
    }
}
