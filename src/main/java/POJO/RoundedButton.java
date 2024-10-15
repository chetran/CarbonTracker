package POJO;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {
    private int radius;
    private Color defaultColor;
    private Color pressedColor;

    // Green button rounded button
    public RoundedButton(String text) {
        this(text, new Color(0x678552));
    }

    // Constructor with custom hex color
    public RoundedButton(String text, int colorHex) {
        this(text, new Color(colorHex));
    }

    // Constructor with custom Color object
    public RoundedButton(String text, Color defaultColor) {
        super(text);
        this.radius = 20;
        setButtonColors(defaultColor);

        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);

        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                setBackground(pressedColor);
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                setBackground(defaultColor);
            }
        });
    }

    private void setButtonColors(Color defaultColor) {
        this.defaultColor = defaultColor;
        this.pressedColor = defaultColor.darker();
        setBackground(defaultColor);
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
