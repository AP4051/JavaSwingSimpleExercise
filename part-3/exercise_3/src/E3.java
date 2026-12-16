import javax.swing.SwingUtilities;

public class E3 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ThemeColorSelectorApp().setVisible(true));
    }
}