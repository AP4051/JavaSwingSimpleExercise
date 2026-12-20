
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GreetingFormApp extends JFrame implements ActionListener {

    private JTextField nameField;
    private JButton greetButton;
    private JLabel messageLabel;

    public GreetingFormApp() {
        setTitle("Greeting Form");

        nameField = new JTextField(15);
        greetButton = new JButton("Greet");
        messageLabel = new JLabel(
            "Enter your name and press Greet.",
            SwingConstants.CENTER
        );

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(greetButton);

        setLayout(new BorderLayout());

        add(inputPanel, BorderLayout.NORTH);
        add(messageLabel, BorderLayout.CENTER);
    }
}
