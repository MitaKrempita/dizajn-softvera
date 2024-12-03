package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.RoomElement;
import raf.draft.dsw.model.structures.elements.Toilet;

import javax.swing.*;
import java.awt.*;

public abstract class Painter{
    private RoomElement model;
    private CustomJPanel panel;
    private JTabbedPane tabovi = MainFrame.getInstance().getTabovi();
    CustomJPanel selectedTab= (CustomJPanel) this.tabovi.getSelectedComponent();

    public abstract void paint(Graphics2D g2D);



    private void applyTransformations(Graphics2D g2d) {
        g2d.rotate(Math.toRadians(model.getRotation()), model.getLocation().x + model.getDimension().width / 2,
                model.getLocation().y + model.getDimension().height / 2);
    }
}
