package raf.draft.dsw.gui.swing;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.model.messages.ErrorCode;

import javax.swing.*;
import java.awt.*;

public class AboutUsPanel extends JPanel {

    private ImageIcon imageIcon;

    public AboutUsPanel() {

        try {
            imageIcon = new ImageIcon(getClass().getResource("/images/importantimage.jpg"));
        }
        catch (Exception e) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.MISSING_IMAGE);
        }
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imageIcon != null) {
            imageIcon.paintIcon(this, g, 65, 30);
        }
    }

}
