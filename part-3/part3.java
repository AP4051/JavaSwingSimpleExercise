import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class part3 extends JFrame implements ActionListener {

    JPanel panel;
    JButton redButton;
    JButton greenButton;
    JButton blueButton;

    public part3() {

        setTitle("Theme Color Selector");

        panel = new JPanel();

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
        add(panel, BorderLayout.CENTER);

        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String color = e.getActionCommand();

        switch (color) {
            case "RED":
                panel.setBackground(Color.RED);
                break;

            case "GREEN":
                panel.setBackground(Color.GREEN);
                break;

            case "BLUE":
                panel.setBackground(Color.BLUE);
                break;
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            part3 app = new part3();
            app.setVisible(true);
        });
    }
}

