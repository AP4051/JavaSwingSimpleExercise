import javax.swing.*;

public class E1{
    public static  void main(String args[]){
        SwingUtilities.invokeLater(() -> new ClickCounterApp().setVisible(true));
    }
}