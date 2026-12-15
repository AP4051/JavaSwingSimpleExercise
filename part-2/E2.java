import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class GreetingFormApp extends JFrame implements ActionListener {
    // Part 1: Field Declarations
    private JTextField nameField;
    private JButton greetButton;
    private JLabel messageLabel;

     // Part 2: Constructor Setup
    public GreetingFormApp() {
        setTitle("Greeting Form");
        nameField = new JTextField(15);