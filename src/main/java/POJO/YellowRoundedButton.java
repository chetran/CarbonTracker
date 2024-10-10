package POJO;

import java.awt.*;

public class YellowRoundedButton extends RoundedButton {
    public YellowRoundedButton(String text) {
        super(text);
        // Override the defaultColor to blue
        this.defaultColor = new Color(0xD1DB43);  // Set the button color to a blue shade
        this.pressedColor = defaultColor.darker();  // Set the pressed button color
        setBackground(defaultColor);  // Set the background to the new blue color
    }
}
