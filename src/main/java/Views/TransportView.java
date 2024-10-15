package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class TransportView extends JPanel {
    private JButton car, plane;
    private int width = getWidth()/2;
    private int height = getHeight();

    public TransportView()
    {
        setUpUI();
    }
    public void setUpUI()
    {

        setLayout(new BorderLayout());
        car = new JButton();
        car.setPreferredSize(new Dimension(850,500));
        car.setBackground(Color.decode("#D36145"));
        car.setOpaque(true);
        car.setBorderPainted(false);
        car.setIcon(new ImageIcon("assets/images/car.png"));

        plane = new JButton();
        plane.setPreferredSize(new Dimension(850,500));
        plane.setBackground(Color.decode("#74ADBB"));
        plane.setOpaque(true);
        plane.setBorderPainted(false);
        plane.setIcon(new ImageIcon("assets/images/plane.png"));

        add(plane, BorderLayout.WEST);
        add(car,BorderLayout.EAST);

        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int height = getHeight();
                int width = getWidth();
                boolean isSmall = false;
                car.setPreferredSize(new Dimension(width/2, height));
                plane.setPreferredSize(new Dimension(width/2,height));
                if(height<=500|| width<=1000)
                {
                    if (!isSmall)
                    {
                        isSmall = true;
                        plane.setIcon(new ImageIcon("assets/images/planeSmall.png"));
                        car.setIcon(new ImageIcon("assets/images/carSmall.png"));
                    }

                }
                else if (isSmall = true)
                {
                    isSmall = false;
                    plane.setIcon(new ImageIcon("assets/images/plane.png"));
                    car.setIcon(new ImageIcon("assets/images/car.png"));
                }
                plane.revalidate();
                car.revalidate();
            }
        });

    }
    public void setFlightEmissionAction(ActionListener electricityEmissionAction) {
        plane.addActionListener(electricityEmissionAction);
    }

    public void setCarEmissionAction(ActionListener statisticAction) {
        car.addActionListener(statisticAction);
    }
}
