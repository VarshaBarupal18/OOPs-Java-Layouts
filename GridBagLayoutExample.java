import java.awt.*;
import javax.swing.*;

public class GridBagLayoutExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GridBagLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Set GridBagLayout for the frame
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Add a button to (0, 0) with default constraints
        gbc.gridx = 0; // Column
        gbc.gridy = 0; // Row
        frame.add(new JButton("Button 1"), gbc);

        // Add a button to (1, 0) that spans two columns
        gbc.gridx = 1; 
        gbc.gridy = 0;
        gbc.gridwidth = 2; // Spans 2 columns
        frame.add(new JButton("Button 2"), gbc);

        // Add a button to (0, 1) with extra padding
        gbc.gridx = 0; 
        gbc.gridy = 1;
        gbc.gridwidth = 1; // Reset column span
        gbc.insets = new Insets(10, 10, 10, 10); // Padding: top, left, bottom, right
        frame.add(new JButton("Button 3"), gbc);

        // Add a button to (1, 1) that spans 2 rows
        gbc.gridx = 1; 
        gbc.gridy = 1;
        gbc.gridheight = 2; // Spans 2 rows
        frame.add(new JButton("Button 4"), gbc);

        // Add a button to (0, 2) with horizontal stretching
        gbc.gridx = 0; 
        gbc.gridy = 2;
        gbc.gridheight = 1; // Reset row span
        gbc.fill = GridBagConstraints.HORIZONTAL; // Stretch horizontally
        frame.add(new JButton("Button 5"), gbc);

        // Add a button to (1, 3) with weight
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0; // Extra space allocation
        gbc.weighty = 1.0;
        frame.add(new JButton("Button 6"), gbc);

        frame.setVisible(true);
    }
}
