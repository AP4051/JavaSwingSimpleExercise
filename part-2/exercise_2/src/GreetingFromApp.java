import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GreetingFromApp extends JFrame implements ActionListener{

    private JTextField nameField;
    private JButton greetButton;
    private JLabel messageLabel;

    public GreetingFromApp(){
        setTitle("Greeting From App");
        nameField = new JTextField(15);
        greetButton = new JButton("Greet");
        messageLabel = new JLabel("Enter your name and press Greet", SwingConstants.CENTER);

        greetButton.addActionListener(this);

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name: "));
        inputPanel.add(nameField);
        inputPanel.add(greetButton);

        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(messageLabel, BorderLayout.CENTER);

    }

    @Override
    public void actionPerformed(ActionEvent e){
        String name = nameField.getText().trim();
        if(name.isEmpty()){
            messageLabel.setText("Please enter a name");
        } else {
            messageLabel.setText("Hello, " + name + "!");
        }
    }
}
