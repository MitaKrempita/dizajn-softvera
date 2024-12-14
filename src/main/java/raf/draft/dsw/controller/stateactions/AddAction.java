package raf.draft.dsw.controller.stateactions;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.controller.state.concrete.AddState;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.reflect.Constructor;
import java.util.Random;

public class AddAction extends AbstractStateAction {

    private JTabbedPane tabovi;
    private CustomJPanel selectedTab;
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
