import javax.swing.*;
import java.awt.*;

public class FlowLayoutExample {
    public static void main(String[] args) {
        // Create a new Jframe 
        JFrame frame = new JFrame("FlowLayout");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set FlowLayout for the frame   
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Add some buttons
        frame.add(new JButton("Button 1"));
        frame.add(new JButton("Button 2"));
        frame.add(new JButton("Button 3"));
        frame.add(new JButton("Button 4"));
        frame.add(new JButton("Button 5"));

        // Make the frame visible 
        frame.setVisible(true);
    }
}
 