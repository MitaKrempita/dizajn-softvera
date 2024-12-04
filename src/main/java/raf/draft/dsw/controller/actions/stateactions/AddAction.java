package raf.draft.dsw.controller.actions.stateactions;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.controller.actions.AbstractRoomAction;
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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Random;

public class AddAction extends AbstractStateAction {

    private JTabbedPane tabovi;
    CustomJPanel selectedTab;
    Random random = new Random();

    public AddAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/add.png"));
        putValue(NAME, "Add");
        putValue(SHORT_DESCRIPTION, "Add");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton sourceButton = (JButton) e.getSource();
        JPopupMenu popupMenu = new JPopupMenu();
        popunjavanje(sourceButton, popupMenu);

        popupMenu.show(sourceButton, -popupMenu.getPreferredSize().width, sourceButton.getHeight() / 2);
    }

    public void popunjavanje(JButton sourceButton, JPopupMenu popupMenu) {
        for (int i = 0; i < Opcije.values().length; i++) {
            JMenuItem option = new JMenuItem(Opcije.values()[i].name());
            option.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                   tabovi= MainFrame.getInstance().getTabovi();
                    selectedTab= (CustomJPanel) tabovi.getSelectedComponent();
                    addingRoomElement(option);
                }
            });
            popupMenu.add(option);
        }
    }

    public void addingRoomElement(JMenuItem option) {

        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

        if (selected!=null) {
            DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();
            Room room = (Room) selected.getDraftNode();


            if (selectedType== DraftNode.DraftNodeType.ROOM) {
                RoomElement element = null;


                for (Opcije opcija : Opcije.values()) {
                    if (option.getText().equals(opcija.name())) {
                        try {
                            Class<? extends RoomElement> clazz = opcija.getRoomElementClass();
                            Constructor<? extends RoomElement> constructor = clazz.getConstructor(
                                    String.class, DraftNode.class, Point.class, Dimension.class, int.class);

                            int width = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite širinu"));
                            int height = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite visinu"));
                            element = constructor.newInstance(
                                    "New Element" + random.nextInt(0,50000), selected.getDraftNode(),
                                    new Point(selectedTab.getWidth()/4, selectedTab.getHeight()/4),
                                    new Dimension(width, height), 0);

                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                        break;
                    }
                }

                if (element != null) {

                    element.setOpcije(Opcije.valueOf(option.getText()));
                    int flag=0;
                    for(int i=0; i<room.furniture.size();i++)
                    {
                       if(room.furniture.get(i).equals(element))
                       {
                           flag++;
                       }

                    }
                    if(flag==0)
                    {
                        room.furniture.add(element);
                    }

                    MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.ROOM_ELEMENT);
                }
            } else {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
            }
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
        }
    }
}
