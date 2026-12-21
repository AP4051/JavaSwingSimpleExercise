import javax.swing.*;
import java.awt.event.*;

public class ClickCounterApp extends JFrame implements ActionListener {

    private int count = 0;
    private JLabel countLabel;
    private JButton clickButton;

    public ClickCounterApp() {
        setTitle("Click Counter");
        counterLabel = new JLabel("Clicks: 0", SwingConstants.CENTER);
        clickButton = new JButton("Click Me");
        clickButton.addActionListener(this);

        setLayout(new BorderLayout());
        add(counterLabel, BorderLayout.CENTER);
        add(clickButton, BorderLayout.SOUTH);
    }

}