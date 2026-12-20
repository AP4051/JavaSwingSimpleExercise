import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class E4 extends JFrame implements ActionListener {
    private final JTextField txtName;
    private final JTextField txtEmail;
    private final JPasswordField txtPassword;
    private final JRadioButton rbMale;
    private final JRadioButton rbFemale;
    private final JCheckBox cbJava;
    private final JCheckBox cbPython;
    private final JCheckBox cbCpp;
    private final JButton btnSubmit;

    public E4() {
        setTitle("User Registration");
        setSize(520, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        txtName = new JTextField(20);
        txtEmail = new JTextField(20);
        txtPassword = new JPasswordField(20);
        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        cbJava = new JCheckBox("Java");
        cbPython = new JCheckBox("Python");
        cbCpp = new JCheckBox("C++");
        btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(this);

        addRow(panel, gbc, 0, "Name:", txtName);
        addRow(panel, gbc, 1, "Email:", txtEmail);
        addRow(panel, gbc, 2, "Password:", txtPassword);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);
        addRow(panel, gbc, 3, "Gender:", genderPanel);

        JPanel interestPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        interestPanel.add(cbJava);
        interestPanel.add(cbPython);
        interestPanel.add(cbCpp);
        addRow(panel, gbc, 4, "Interests:", interestPanel);

        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnSubmit, gbc);

        add(panel);
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, Component field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());
        String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "Unspecified";

        StringBuilder interests = new StringBuilder();
        if (cbJava.isSelected()) interests.append("Java ");
        if (cbPython.isSelected()) interests.append("Python ");
        if (cbCpp.isSelected()) interests.append("C++ ");
        if (interests.length() == 0) interests.append("None");

        JOptionPane.showMessageDialog(this,
                "Name: " + name + "\n" +
                        "Email: " + email + "\n" +
                        "Password: " + (password.isEmpty() ? "Not entered" : "Entered") + "\n" +
                        "Gender: " + gender + "\n" +
                        "Interests: " + interests.toString().trim(),
                "Registration Details", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new E4().setVisible(true));
    }
}
