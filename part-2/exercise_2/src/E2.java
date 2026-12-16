import javax.swing.SwingUtilities;

public class E2 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GreetingFromApp().setVisible(true));
    }
}