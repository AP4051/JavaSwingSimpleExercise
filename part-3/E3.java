JPanel mainPanel;
JButton redButton;
JButton greenButton;
JButton blueButton;

public ThemeColorSelectorApp() {

    setTitle("Theme Color Selector");
    setSize(400, 300);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    // Create main panel
    mainPanel = new JPanel();

    // Create buttons
    redButton = new JButton("Red");
    greenButton = new JButton("Green");
    blueButton = new JButton("Blue");

    // Set action commands
    redButton.setActionCommand("RED");
    greenButton.setActionCommand("GREEN");
    blueButton.setActionCommand("BLUE");

    // Add action listeners
    redButton.addActionListener(this);
    greenButton.addActionListener(this);
    blueButton.addActionListener(this);

    // Create button panel
    JPanel buttonPanel = new JPanel();

    buttonPanel.add(redButton);
    buttonPanel.add(greenButton);
    buttonPanel.add(blueButton);

    // Set layout
    setLayout(new BorderLayout());

    add(buttonPanel, BorderLayout.NORTH);
    add(mainPanel, BorderLayout.CENTER);
}

// Handle button clicks
@Override
public void actionPerformed(ActionEvent e) {

    String command = e.getActionCommand();

    if (command.equals("RED")) {
        mainPanel.setBackground(Color.RED);
    }

    else if (command.equals("GREEN")) {
        mainPanel.setBackground(Color.GREEN);
    }

    else if (command.equals("BLUE")) {
        mainPanel.setBackground(Color.BLUE);
    }
}

// Main method
public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {
        ThemeColorSelectorApp app = new ThemeColorSelectorApp();
        app.setVisible(true);
    });
}