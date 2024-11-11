package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

@Getter
@Setter
public class AboutUsAction extends AbstractRoomAction {

    public AboutUsAction(){
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/about_us.png"));
        putValue(NAME, "About Us");
        putValue(SHORT_DESCRIPTION, "About Us");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String text = "Neki tekst";
        Image image = new ImageIcon("/images/importantimage").getImage();


        JOptionPane.showMessageDialog(null, text, "About Us", JOptionPane.PLAIN_MESSAGE, loadIcon("/images/nedostajucaSlika.png"));


    }
}