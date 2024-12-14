package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;
import raf.draft.dsw.model.structures.elements.Bathtub;
import raf.draft.dsw.model.structures.elements.Table;

import javax.swing.*;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.text.AttributedCharacterIterator;
import java.util.Map;

public class BathtubPainter extends Painter{
    private Bathtub bathtub;
    private JTabbedPane tabovi = MainFrame.getInstance().getTabovi();
    private CustomJPanel selectedTab;
    private Room room;

    public BathtubPainter(Bathtub bathtub) {
        this.bathtub = bathtub;
        Component selectedComponent = tabovi.getSelectedComponent();

        if (selectedComponent instanceof JScrollPane) {
            JScrollPane scrollPane = (JScrollPane) selectedComponent;
            selectedTab = (CustomJPanel) scrollPane.getViewport().getView();
        } else if (selectedComponent instanceof CustomJPanel) {
            selectedTab = (CustomJPanel) selectedComponent;
        } else {
            throw new IllegalStateException("Selected component is not a JScrollPane or CustomJPanel.");
        }

        selectedTab.setElementPainter(this);
    }
    @Override
    public void paint(Graphics2D g2D) {
        int x = Math.round(bathtub.getLocation().x * selectedTab.getRazlikaX());
        int y =Math.round(bathtub.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(bathtub.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(bathtub.getDimension().height/ selectedTab.getRazlikaHei());
        g2D.drawRect(x, y, width, height);


        g2D.drawOval(x+width/4, y+height/8, width/2, (3*height)/4);
        if (selectedTab != null) {
            selectedTab.repaint();
        }

    }



}
