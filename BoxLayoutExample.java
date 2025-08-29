import javax.swing.*;
import java.awt.*;

public class BoxLayoutExample {
    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("BoxLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        // Create a panel and set BoxLayout to arrange components vertically
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Add buttons to the panel
        panel.add(new JButton("Button 1"));
        panel.add(Box.createVerticalStrut(10)); // Add vertical spacing
        panel.add(new JButton("Button 2"));
        panel.add(Box.createVerticalStrut(10)); // Add vertical spacing
        panel.add(new JButton("Button 3"));

        // Add panel to frame and display the frame
        frame.add(panel);
        frame.setVisible(true);
    }
}
