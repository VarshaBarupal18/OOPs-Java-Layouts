import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CardLayoutExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("CardLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Create a JPanel with CardLayout
        JPanel cardPanel = new JPanel(new CardLayout());

        // Create different cards
        JPanel card1 = new JPanel();
        card1.add(new JLabel("This is Card 1"));
        JPanel card2 = new JPanel();
        card2.add(new JLabel("This is Card 2"));
        JPanel card3 = new JPanel();
        card3.add(new JLabel("This is Card 3"));
        JPanel card4 = new JPanel();
        card4.add(new JLabel("This is Card 4"));

        // Add cards to the cardPanel with a unique name
        cardPanel.add(card1, "Card 1");
        cardPanel.add(card2, "Card 2");
        cardPanel.add(card3, "Card 3");
        cardPanel.add(card4, "Card 4");

        // Create a button panel to switch cards
        JPanel buttonPanel = new JPanel();
        JButton nextButton = new JButton("Next");
        JButton prevButton = new JButton("Previous");
        buttonPanel.add(prevButton);
        buttonPanel.add(nextButton);

        // Add ActionListeners to switch between cards
        CardLayout cl = (CardLayout)(cardPanel.getLayout());

        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cl.next(cardPanel); // Go to the next card
            }
        });

        prevButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cl.previous(cardPanel); // Go to the previous card
            }
        });

        // Add panels to the frame
        frame.add(cardPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
