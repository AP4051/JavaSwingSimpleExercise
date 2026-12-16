import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class ClickCounterApp extends JFrame implements ActionListener {
    // Part 1: Field Declarations
    private JLabel counterLabel;
    private JButton clickButton;
    private int count = 0;

      // Part 2: Constructor Setup
    public ClickCounterApp() {
        setTitle("Click Counter");
        counterLabel = new JLabel("Clicks: 0", SwingConstants.CENTER);
        clickButton = new JButton("Click Me");
        clickButton.addActionListener(this);
        setLayout(new BorderLayout());
        add(counterLabel, BorderLayout.CENTER);
        add(clickButton, BorderLayout.SOUTH);

         setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

          // Part 3: Event Handling
    @Override
    public void actionPerformed(ActionEvent e) {
        count++; // Increment the counter
        counterLabel.setText("Clicks: " + count);
    }

          // Part 4: Application Entry Point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClickCounterApp().setVisible(true));
    }
}