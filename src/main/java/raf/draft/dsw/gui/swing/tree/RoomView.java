package raf.draft.dsw.gui.swing.tree;

import lombok.Getter;
import raf.draft.dsw.controller.RoomListener;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

@Getter
public class RoomView extends JPanel implements ISubscriber {
    private final JTabbedPane tabovi;

    public RoomView(JTabbedPane tabovi) {
        this.tabovi = tabovi;
        RoomListener roomListener = new RoomListener();

        tabovi.addMouseListener(roomListener);
        //TODO: move mouseClicked to EditRoomState.handleClick(RoomView roomView, Point point)
//        tabovi.addMouseListener(new MouseAdapter() {
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                if (tabovi.getSelectedComponent() != null) {
//                    CustomJPanel selectedTab = (CustomJPanel) tabovi.getSelectedComponent();
//                    if (selectedTab.isNovajlija()) {
//                        selectedTab.setNovajlija(false);
//                        int width = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite širinu"));
//                        int height = Integer.parseInt(JOptionPane.showInputDialog(null, "Unesite visinu"));
//                        selectedTab.setDimension(new Dimension(width, height));
//                        ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Provera popunjenosti" + selectedTab);
//                        selectedTab.repaint();
//                    }
//                }
//            }
//        });


    }


    @Override
    public void updateSubscriber(String subscriberMessage) {
        if (subscriberMessage.contains("Dodavanje tabova")) {
            DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();
            OdaberiTabPoImenu(selected.getDraftNode().getName());
            DodelaTabova(selected);
            ObojiTabove();
        }
    }

    private void OdaberiTabPoImenu(String ime) {
        for (int i = 0; i < tabovi.getTabCount(); i++) {
            if (tabovi.getTitleAt(i).equals(ime)) {
                tabovi.setSelectedIndex(i);
                return;
            }
        }
    }

    private void DodelaTabova(DraftTreeItem selected) {
        for (int i = 0; i < selected.getChildCount(); i++) {
            DraftTreeItem dete = (DraftTreeItem) selected.getChildAt(i);
            if (dete.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING) {
                Color buildingColor = ((Building) dete.getDraftNode()).getColor();

                for (int j = 0; j < dete.getChildCount(); j++) {
                    DraftTreeItem unuce = (DraftTreeItem) dete.getChildAt(j);
                    String tabIme = unuce.getDraftNode().getName();
                    if (!daLiVecPostojiTab(tabIme)) {
                        CustomJPanel tab = new CustomJPanel((Building) dete.getDraftNode(), new Dimension(1, 1), true);
                        tabovi.addTab(tabIme, tab);
                        tabovi.setBackgroundAt(j, buildingColor);

                    }
                }
            } else if (dete.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) {
                if (!daLiVecPostojiTab(dete.getDraftNode().getName())) {
                    String tabIme = dete.getDraftNode().getName();
                    CustomJPanel tab = new CustomJPanel(null, new Dimension(0, 0), true);
                    if (dete.getDraftNode().getParent().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING) {
                        dete.getDraftNode().getParent();
                        tab = new CustomJPanel((Building) dete.getDraftNode().getParent(), new Dimension(0, 0), true);
                    }
                    tabovi.addTab(tabIme, tab);
                    ObojiTabove();
                }
            }

        }
    }

    public void ObojiTabove() {
        for (int i = 0; i < tabovi.getTabCount(); i++) {

            Component component = tabovi.getComponentAt(i);
            CustomJPanel jp = (CustomJPanel) component;
            if (jp.otac != null)
                tabovi.setBackgroundAt(i, jp.otac.getColor());
            else tabovi.setBackgroundAt(i, Color.white);
        }
    }

    private Boolean daLiVecPostojiTab(String ime) {
        for (int i = 0; i < tabovi.getTabCount(); i++) {
            if (tabovi.getTitleAt(i).equals(ime)) {
                return true;
            }
        }
        return false;
    }

}
