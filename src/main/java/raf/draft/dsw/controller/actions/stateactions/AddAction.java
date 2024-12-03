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

public class AddAction extends AbstractStateAction {

   // private JTabbedPane tabovi = MainFrame.getInstance().getTabovi();
 //   CustomJPanel selectedTab= (CustomJPanel) this.tabovi.getSelectedComponent();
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
        popunjavanje(sourceButton,popupMenu);

        popupMenu.show(sourceButton, -popupMenu.getPreferredSize().width, sourceButton.getHeight() / 2);
    }
    public void popunjavanje(JButton sourceButton, JPopupMenu popupMenu) {
        for(int i=0;i<Opcije.values().length;i++)
        {
            JMenuItem option = new JMenuItem(Opcije.values()[i].name());
            option.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    addingRoomElement(option);
                }
            });
            popupMenu.add(option);
        }
    }
    public void addingRoomElement(JMenuItem option) {
        if ((DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode() != null) {
            DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
            DraftNode.DraftNodeType selectedType = selected.getDraftNode().getDraftNodeType();
           // if (selectedTab!=null)
            if(selectedType == DraftNode.DraftNodeType.ROOM){
                RoomElement element = null;
                for (Opcije opcija : Opcije.values()) {
                    if (option.getText().equals(opcija.name())) {
                        try {
                            Class<? extends RoomElement> clazz = opcija.getRoomElementClass();
                            Constructor<? extends RoomElement> constructor = clazz.getConstructor(
                                    String.class, DraftNode.class, Point.class, Dimension.class, int.class);
                            element = constructor.newInstance(
                                    "New Element", selected.getDraftNode(), new Point(0, 0), new Dimension(100, 100), 0);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                        break;
                    }
                }

                if (element != null) {
                    element.setOpcije(Opcije.valueOf(option.getText()));
                    MainFrame.getInstance().getDraftTree().addChild(selected, DraftNode.DraftNodeType.ROOM_ELEMENT);
                }
            }
            else{
              /*Promeni ovo leba ti */  ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
            }
        }
        else
        {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_CREATION_MUST_HAVE_SELECTED_PROJECT_OR_BUILDING);
        }
    }

}

