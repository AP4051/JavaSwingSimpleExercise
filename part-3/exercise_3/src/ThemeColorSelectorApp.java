import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ThemeColorSelectorApp extends JFrame implements ActionListener {

    private JButton redButton;
    private JButton greenButton;
    private JButton blueButton;
    private JPanel mainPanel;


    public ThemeColorSelectorApp() {
        setTitle("Theme Color Selector");

        mainPanel = new JPanel();

        redButton = new JButton("Red");
        greenButton = new JButton("Green");
        blueButton = new JButton("Blue");

        redButton.setActionCommand("RED");
        greenButton.setActionCommand("GREEN");
        blueButton.setActionCommand("BLUE");


        redButton.addActionListener(this);
        greenButton.addActionListener(this);
        blueButton.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(redButton);
        buttonPanel.add(greenButton);
        buttonPanel.add(blueButton);

        setLayout(new BorderLayout());
        add(buttonPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "RED": mainPanel.setBackground(Color.RED); break;
            case "GREEN": mainPanel.setBackground(Color.GREEN); break;
            case "BLUE": mainPanel.setBackground(Color.BLUE); break;
        }
    }

}
