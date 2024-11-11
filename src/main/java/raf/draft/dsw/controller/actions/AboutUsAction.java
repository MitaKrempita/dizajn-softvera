package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.AboutUsPanel;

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

        //JOptionPane.showMessageDialog(null, text, "About Us", JOptionPane.PLAIN_MESSAGE, loadIcon("/images/nedostajucaSlika.png"));

        JFrame frame = new JFrame();
        JLabel student1 = new JLabel();
        student1.setText("Nikola Mitrović 95/24 SI");
        JLabel student2 = new JLabel();
        student2.setText("Dušan Stojadinović 67/24 SI");
        frame.setLayout(new BorderLayout());
        AboutUsPanel aboutUsPanel = new AboutUsPanel();
        frame.add(aboutUsPanel,BorderLayout.CENTER);
        frame.add(student1, BorderLayout.NORTH);
        frame.add(student2, BorderLayout.SOUTH);

        frame.setTitle("About Us");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);




    }
}