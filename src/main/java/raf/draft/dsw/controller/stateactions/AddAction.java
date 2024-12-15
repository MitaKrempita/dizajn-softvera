package raf.draft.dsw.controller.stateactions;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.controller.state.concrete.AddState;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.Random;

public class AddAction extends AbstractStateAction {

    private JTabbedPane tabovi;
    private RoomView selectedTab;
    private Random random = new Random();
    private Point point;
    private JMenuItem selectedOption;
    private Room room;

    public AddAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_D, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/add.png"));
        putValue(NAME, "Add");
        putValue(SHORT_DESCRIPTION, "Add");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton sourceButton = (JButton) e.getSource();
        JPopupMenu popupMenu = new JPopupMenu();
        populatePopupMenu(sourceButton, popupMenu);
        popupMenu.show(sourceButton, -popupMenu.getPreferredSize().width, sourceButton.getHeight() / 2);
        MainFrame.getInstance().getProjectView().startAddState();
    }

    private void populatePopupMenu(JButton sourceButton, JPopupMenu popupMenu) {
        for (int i = 0; i < Opcije.values().length; i++) {
            JMenuItem option = new JMenuItem(Opcije.values()[i].name());
            option.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    selectedOption = option;
                    AddState.setSelectedOption(selectedOption);
                    System.out.println("Selected option: " + selectedOption.getText());
                }
            });
            popupMenu.add(option);
        }
    }
}
