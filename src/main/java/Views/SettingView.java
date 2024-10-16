package Views;

import POJO.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SettingView extends JPanel {
    private RoundedButton resetData,changeProfilePic,homeButton;
    private JLabel profilePictureLabel;
    private JLabel nameLabel;
    private ImageIcon profilePicIcon;
    private Font BTN_FONT = new Font("Helvetica", Font.PLAIN, 30);
    private Font LBL_FONT = new Font("Helvetica", Font.PLAIN, 30);
    private Dimension BTN_DIM = new Dimension(350,100);
    public SettingView()
    {
        setUpUI();
    }
    public void setUpUI() {
        setBackground(Color.decode("#D7EEC8"));
        setOpaque(true);

        setLayout(new BorderLayout());
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(100, 100, 100, 100);
        gbc.fill = GridBagConstraints.VERTICAL;

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        homeButton = new RoundedButton("Home");
        homeButton.setFont(new Font("Helvetica", Font.PLAIN, 20));
        homeButton.setBackground(Color.decode("#678552"));
        homeButton.setBorderPainted(false);
        homeButton.setPreferredSize(new Dimension(100, 50));

        topPanel.add(homeButton);
        add(topPanel, BorderLayout.NORTH);


        JPanel left = new JPanel(new BorderLayout());
        JPanel leftGrid = new JPanel(new GridBagLayout());
        leftGrid.setOpaque(false);
        left.setOpaque(false);

        profilePictureLabel = new JLabel();
        //profilePictureLabel.setIcon(new ImageIcon("assets/images/defaultPP.png"));
        profilePictureLabel.setPreferredSize(new Dimension(300,300));

        gbc.gridx = 0;
        gbc.gridy = 0;
        leftGrid.add(profilePictureLabel, gbc);

        nameLabel = new JLabel();
        nameLabel.setOpaque(false);
        nameLabel.setFont(LBL_FONT);

        gbc.gridy = 1;

        leftGrid.add(nameLabel,gbc);

        left.add(leftGrid,BorderLayout.CENTER);

        JPanel right = new JPanel(new GridBagLayout());
        right.setOpaque(false);


        changeProfilePic = new RoundedButton("Change Avatar");
        changeProfilePic.setBorderPainted(false);
        changeProfilePic.setPreferredSize(BTN_DIM);
        changeProfilePic.setFont(BTN_FONT);

        gbc.gridx = 0;
        gbc.gridy = 0;

        right.add(changeProfilePic,gbc);

        resetData = new RoundedButton("Reset Data", 0x68557F);
        resetData.setBorderPainted(false);
        resetData.setPreferredSize(BTN_DIM);
        resetData.setFont(BTN_FONT);

        gbc.gridy = 1;
        right.add(resetData,gbc);

        gbc.gridx=0;
        gbc.gridy = 0;
        centerPanel.add(left, gbc);
        gbc.gridx = 1;
        centerPanel.add(right,gbc);
        add(centerPanel, BorderLayout.CENTER);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int height = getHeight();
                int width = getWidth();
                int side;
                profilePictureLabel.setPreferredSize(new Dimension(width, height));
                if (height >= width) {
                    side = width / 4;
                } else {
                    side = height / 4;
                }
                setSizeProfilePictureLabel(side);
                profilePictureLabel.revalidate();
                BTN_DIM = new Dimension(side * 2, side / 3);
                changeProfilePic.setPreferredSize(BTN_DIM);
                resetData.setPreferredSize(BTN_DIM);
            }
        });
    }

    public void setUserInfo(String name) {
        nameLabel.setText(name);
    }
    public void setHomeButtonAction(ActionListener homebuttonAction) {
        homeButton.addActionListener(homebuttonAction);
    }

    public void setChangeProfilePicAction(ActionListener changeProfilePicAction) {
        changeProfilePic.addActionListener(changeProfilePicAction);
    }
    public void setResetDataAction(ActionListener resetDataAction) {
       resetData.addActionListener(resetDataAction);
    }

    public void setProfilePictureLabel(ImageIcon imageFile) {
        // Get the image from the ImageIcon
        Image img = imageFile.getImage();

        // Resize the image to fit in the label
        Image scaledImg = img.getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        profilePicIcon = new ImageIcon(scaledImg);
        // Set the scaled image as the new ImageIcon for the label
        profilePictureLabel.setIcon(profilePicIcon);
    }

    public void setSizeProfilePictureLabel(int side)
    {
        Image scaledProfileImage = profilePicIcon.getImage().getScaledInstance(side,side, Image.SCALE_SMOOTH);
        profilePictureLabel.setIcon(new ImageIcon(scaledProfileImage));
    }

}
