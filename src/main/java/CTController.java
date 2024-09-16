import javax.swing.*;
public class CTController extends JFrame {
    public CTController() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocation(100, 100);

        CTView view = new CTView();
        setSize(800, 400);
        add(view);

        setVisible(true);
    }
    public static void main(String[] args) {
        new CTController();
    }
}
