
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ThemeColorSelectorApp extends JFrame implements ActionListener {

    private JPanel mainPanel;
    private JButton redButton;
    private JButton greenButton;
    private JButton blueButton;

    public ThemeColorSelectorApp() {
        setTitle("Theme Color Selector");

        mainPanel = new JPanel();

        redButton = new JButton("Red");
        greenButton = new JButton("Green");
        blueButton = new JButton("Blue");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(redButton);
        buttonPanel.add(greenButton);
        buttonPanel.add(blueButton);

        setLayout(new BorderLayout());

        add(buttonPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }
}
