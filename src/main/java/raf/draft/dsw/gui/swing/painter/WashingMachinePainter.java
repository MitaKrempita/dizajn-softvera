package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.elements.WashingMachine;

import java.awt.*;

public class WashingMachinePainter extends Painter {
    WashingMachine washingMachine;
    private RoomView selectedTab= (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();
    private Room room;

    public WashingMachinePainter(WashingMachine washingMachine)
    {
        this.washingMachine = washingMachine;
        room = selectedTab.getRoom();
        if(!room.getFurniture().contains(washingMachine)) {
            room.getFurniture().add(washingMachine);
        }
        if(!room.getChildren().contains(washingMachine))
        {
            room.addChild(washingMachine);
        }
        selectedTab.getElementPainters().add(this);
    }
    @Override
    public void paint(Graphics2D g2D) {
        int x = Math.round(washingMachine.getLocation().x * selectedTab.getRazlikaX());
        int y =Math.round(washingMachine.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(washingMachine.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(washingMachine.getDimension().height/ selectedTab.getRazlikaHei());

        g2D.drawRect(x, y, width, height);
        g2D.drawOval(x+width/4, y+height/4, width/2, height/2);
        if (selectedTab != null) {
            selectedTab.repaint();
        }

    }
}
