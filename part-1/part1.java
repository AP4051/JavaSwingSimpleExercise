
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

    public class part1 extends JFrame implements ActionListener {

        JLabel label;
        JButton button;
        int count = 0;

        public part1() {

            setTitle("Click Counter");

            label = new JLabel("Clicks: 0", SwingConstants.CENTER);

            button = new JButton("Click Me");

            button.addActionListener(this);

            setLayout(new BorderLayout());

            add(label, BorderLayout.CENTER);
            add(button, BorderLayout.SOUTH);

            setSize(350, 150);

            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            setLocationRelativeTo(null);
        }

        @Override
        public void actionPerformed(ActionEvent e) {

            count++;

            label.setText("Clicks: " + count);
        }

        public static void main(String[] args) {

            SwingUtilities.invokeLater(() -> {
                part1 app = new part1();
                app.setVisible(true);
            });
        }
    }
