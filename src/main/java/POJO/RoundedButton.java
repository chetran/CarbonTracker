package POJO;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {
    private int radius;
    private Color defaultColor;  // Default background color
    private Color pressedColor;  // Background color when the button is pressed
    public RoundedButton(String text) {
        super(text);
        this.radius = 10;
        defaultColor = new Color(0x678552);  // Set the default button color (green)
        pressedColor = defaultColor.darker();  // Set the pressed button color to be a darker shade

        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setBackground(defaultColor);
        setForeground(Color.WHITE);

        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                setBackground(pressedColor);  // Change to pressed color
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                setBackground(defaultColor);  // Revert to default color
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }


}