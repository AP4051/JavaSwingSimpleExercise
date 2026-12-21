import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class ClickCounterApp extends JFrame implements ActionListener {

    private int count = 0;
    private JLabel countLabel;
    private JButton clickButton;

    public ClickCounterApp() {
        setTitle("Click Counter");
        countLabel = new JLabel("Clicks: 0", SwingConstants.CENTER);
        clickButton = new JButton("Click Me");
        clickButton.addActionListener(this);
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());
        add(countLabel, BorderLayout.CENTER);
        add(clickButton, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        count++;  // Increment the click counter
        countLabel.setText("Clicks: " + count);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClickCounterApp().setVisible(true));
    }
}