import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClickCounter extends JFrame {

    // Part C: variable to track the number of clicks
    private int count = 0;

    // Components
    private JLabel countLabel;
    private JButton clickButton;

    public ClickCounter() {
        // Part A: set the window title
        super("My Click Counter");

        // Set window size to 300 x 200 pixels
        setSize(300, 200);

        // Close the application when the window is closed
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Use FlowLayout (centers components automatically)
        setLayout(new FlowLayout());

        // Part B: Components
        countLabel = new JLabel("Number of clicks: 0");
        clickButton = new JButton("Click Me!");

        // Part C: Logic (event handling)
        clickButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Increment count
                count++;

                // Update label text
                countLabel.setText("Number of clicks: " + count);
            }
        });

        // Add components to the frame
        add(countLabel);
        add(clickButton);

        // Optional: center the window on the screen
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        // Create and show the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ClickCounter frame = new ClickCounter();
                frame.setVisible(true);
            }
        });
    }
}
