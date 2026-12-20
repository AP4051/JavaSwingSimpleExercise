JTextField nameField;
JTextField emailField;

JRadioButton maleButton;
JRadioButton femaleButton;

JCheckBox programmingBox;
JCheckBox sportsBox;
JCheckBox musicBox;

JButton submitButton;

public RegistrationFormApp() {

    setTitle("Registration Form");
    setSize(400, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    setLayout(new GridLayout(7, 2, 5, 5));

    // Name
    add(new JLabel("Name:"));
    nameField = new JTextField();
    add(nameField);

    // Email
    add(new JLabel("Email:"));
    emailField = new JTextField();
    add(emailField);

    // Gender
    add(new JLabel("Gender:"));

    JPanel genderPanel = new JPanel();

    maleButton = new JRadioButton("Male");
    femaleButton = new JRadioButton("Female");

    ButtonGroup genderGroup = new ButtonGroup();
    genderGroup.add(maleButton);
    genderGroup.add(femaleButton);

    genderPanel.add(maleButton);
    genderPanel.add(femaleButton);

    add(genderPanel);

    // Interests
    add(new JLabel("Interests:"));

    JPanel interestPanel = new JPanel();

    programmingBox = new JCheckBox("Programming");
    sportsBox = new JCheckBox("Sports");
    musicBox = new JCheckBox("Music");

    interestPanel.add(programmingBox);
    interestPanel.add(sportsBox);
    interestPanel.add(musicBox);

    add(interestPanel);

    // Submit Button
    add(new JLabel(""));

    submitButton = new JButton("Submit");
    submitButton.addActionListener(this);

    add(submitButton);
}

@Override
public void actionPerformed(ActionEvent e) {

    String name = nameField.getText();
    String email = emailField.getText();

    String gender = "Not Selected";

    if (maleButton.isSelected()) {
        gender = "Male";
    }

    else if (femaleButton.isSelected()) {
        gender = "Female";
    }

    String interests = "";

    if (programmingBox.isSelected()) {
        interests += "Programming ";
    }

    if (sportsBox.isSelected()) {
        interests += "Sports ";
    }

    if (musicBox.isSelected()) {
        interests += "Music ";
    }

    if (interests.equals("")) {
        interests = "None";
    }

    JOptionPane.showMessageDialog(
            this,
            "Name: " + name +
                    "\nEmail: " + email +
                    "\nGender: " + gender +
                    "\nInterests: " + interests,
            "Registration Details",
            JOptionPane.INFORMATION_MESSAGE
    );
}

public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {
        new RegistrationFormApp().setVisible(true);
    });
}