import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GreetingFormApp extends JFrame implements ActionListener {

    // Part 1: Field Declarations
    private JTextField nameField;
    private JButton greetButton;
    private JLabel messageLabel;

    // Part 2: Constructor Setup
    public GreetingFormApp() {
        setTitle("Greeting Form");
        setSize(450, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        nameField = new JTextField(15);
        greetButton = new JButton("Greet");
        messageLabel = new JLabel(
            "Enter your name and press Greet.",
            SwingConstants.CENTER
        );

        greetButton.addActionListener(this);

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(greetButton);

        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(messageLabel, BorderLayout.CENTER);
    }

    // Part 3: Event Handling
    @Override
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            messageLabel.setText("Please enter a name.");
        } else {
            messageLabel.setText("Hello, " + name + "!");
        }
    }

    // Part 4: Application Entry Point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(
            () -> new GreetingFormApp().setVisible(true)
        );
    }
}