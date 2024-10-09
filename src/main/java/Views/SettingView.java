package Views;

import javax.swing.*;
import java.awt.*;

public class SettingView extends JPanel {
    private JButton resetData,changeProfilePic;
    private ImageIcon profilePic;
    private JLabel nameLabel;
    public SettingView()
    {
        setUpUI();
    }
    public void setUpUI()
    {
        setBackground(Color.decode("#D7EEC8"));
        setOpaque(true);
        /*
        The components of the view should be here

         */
    }
    public void setUserInfo(String name) {
        nameLabel.setText(name);
    }

}
