import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class part4 extends JFrame implements ActionListener {

    JTextField nameField;
    JTextField emailField;
    JPasswordField passwordField;

    JRadioButton maleButton;
    JRadioButton femaleButton;

    JCheckBox javaBox;
    JCheckBox pythonBox;
    JCheckBox cppBox;

    JButton submitButton;

    GridBagConstraints gbc;

    public part4() {

        setTitle("User Registration");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());

        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(20);
        panel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        emailField = new JTextField(20);
        panel.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        panel.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Gender:"), gbc);

        gbc.gridx = 1;

        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");

        ButtonGroup group = new ButtonGroup();
        group.add(maleButton);
        group.add(femaleButton);

        JPanel genderPanel = new JPanel();
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);

        panel.add(genderPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Interests:"), gbc);

        gbc.gridx = 1;

        javaBox = new JCheckBox("Java");
        pythonBox = new JCheckBox("Python");
        cppBox = new JCheckBox("C++");

        JPanel interestPanel = new JPanel();
        interestPanel.add(javaBox);
        interestPanel.add(pythonBox);
        interestPanel.add(cppBox);

        panel.add(interestPanel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 5;

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);

        panel.add(submitButton, gbc);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String name = nameField.getText();
        String email = emailField.getText();

        String gender = "Unspecified";

        if (maleButton.isSelected()) {
            gender = "Male";
        }
        else if (femaleButton.isSelected()) {
            gender = "Female";
        }

        String interests = "";

        if (javaBox.isSelected()) {
            interests += "Java ";
        }

        if (pythonBox.isSelected()) {
            interests += "Python ";
        }

        if (cppBox.isSelected()) {
            interests += "C++ ";
        }

        if (interests.equals("")) {
            interests = "None";
        }

        JOptionPane.showMessageDialog(this,
                "Name: " + name + "\n" +
                        "Email: " + email + "\n" +
                        "Gender: " + gender + "\n" +
                        "Interests: " + interests,
                "Registration Details",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            part4 app = new part4();
            app.setVisible(true);
        });

    }
}
