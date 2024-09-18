import javax.swing.*;

public class CTView extends JPanel {

    private JLabel emission;

    public CTView() {

        setSize(800, 400);
        emission = new JLabel();
        add(emission);
    }

    public void updateEmimission(int value) {
        emission.setText("Your Carbon Emission Estimate: " + value + "g CO2.");
    }
}
