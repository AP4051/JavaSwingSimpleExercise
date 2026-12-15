import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class ClickCounterApp extends JFrame implements ActionListener {
    // Part 1: Field Declarations
    private JLabel counterLabel;
    private JButton clickButton;
    private int count = 0;