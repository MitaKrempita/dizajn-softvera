package raf.draft.dsw.controller;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;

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
        JDialog aboutUsDialog = new JDialog();
        aboutUsDialog.setTitle("About Us");
        aboutUsDialog.setLayout(new BorderLayout());
        aboutUsDialog.setSize(320,220);
        aboutUsDialog.setLocation((Toolkit.getDefaultToolkit().getScreenSize().width)/2 - (320/2), (Toolkit.getDefaultToolkit().getScreenSize().height)/2 - (220/2));
        JPanel aboutUsPanel = new JPanel();

        aboutUsDialog.add(aboutUsPanel, BorderLayout.CENTER);
        aboutUsDialog.setVisible(true);


    }
}