package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.model.messages.ErrorCode;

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
        JFrame frame = new JFrame();
        frame.setTitle("About Us");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(720, 500);
        frame.setLocationRelativeTo(null);

        JLabel student1 = new JLabel();
        student1.setText("Nikola Mitrović 95/24 SI");
        JLabel student2 = new JLabel();
        student2.setText("Dušan Stojadinović 67/24 SI");

        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();

        panel1.add(student1);
        panel2.add(student2);

        ImageIcon imageIcon1;
        ImageIcon imageIcon2;
        try {
            imageIcon1 = new ImageIcon(getClass().getResource("/images/face.jpg"));
            imageIcon2 = new ImageIcon(getClass().getResource("/images/importantimage.jpg"));
            panel1.add(new JLabel(imageIcon1));
            panel2.add(new JLabel(imageIcon2));
        }
        catch (Exception ex){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.MISSING_IMAGE);
            return;
        }

        frame.setLayout(new GridLayout(0,2));

        frame.add(panel1);
        frame.add(panel2);

        frame.setVisible(true);

    }
}