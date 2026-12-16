import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ClickCounterApp extends JFrame implements ActionListener {

    private JLabel counterLabel;
    private JButton clickButton;
    private int count = 0;

    public ClickCounterApp() {
        setTitle("Counter click app");
        setSize(260, 100);
        counterLabel = new JLabel("Clicks: 0", SwingConstants.CENTER);
        clickButton = new JButton("Click Me");
        clickButton.addActionListener(this);

        setLayout(new BorderLayout());
        add(counterLabel, BorderLayout.CENTER);
        add(clickButton, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        count++;
        counterLabel.setText("Clicks: " + count);
    }
}
