import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class part2 extends JFrame implements ActionListener {

    JTextField nameField;
    JButton button;
    JLabel label;

    public part2() {

        setTitle("Greeting Form");

        nameField = new JTextField(15);

        button = new JButton("Greet");

        label = new JLabel("Enter your name and press Greet.", SwingConstants.CENTER);

        button.addActionListener(this);

        JPanel panel = new JPanel();

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(button);

        setLayout(new BorderLayout());

        add(panel, BorderLayout.NORTH);
        add(label, BorderLayout.CENTER);

        setSize(450, 180);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {

            label.setText("Please enter a name.");

        } else {

            label.setText("Hello, " + name + "!");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            part2 app = new part2();
            app.setVisible(true);
        });
    }
}

