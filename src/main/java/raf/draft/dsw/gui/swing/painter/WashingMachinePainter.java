package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.elements.WashingMachine;

import javax.swing.*;
import java.awt.*;

public class WashingMachinePainter extends Painter {
    WashingMachine washingMachine;
    private CustomJPanel selectedTab= (CustomJPanel) MainFrame.getInstance().getTabovi().getSelectedComponent();

    public WashingMachinePainter(WashingMachine washingMachine)
    {
        this.washingMachine = washingMachine;
        selectedTab.setElementPainter(this);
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
