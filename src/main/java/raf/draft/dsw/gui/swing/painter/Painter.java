package raf.draft.dsw.gui.swing.painter;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.MainFrame;

import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.RoomElement;
import javax.swing.*;
import javax.xml.stream.Location;
import java.awt.*;
import java.awt.geom.AffineTransform;

public abstract class Painter {
    @Setter
    @Getter
    private RoomElement model;
    private RoomView panel;

    public abstract void paint(Graphics2D g2D);

    public Graphics2D RotateDrawing(Graphics2D g2D, RoomElement model) {
        panel = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();
        this.model = model;
        model.refreshRectangle();
        AffineTransform af = new AffineTransform();
        int centerX = (model.getRectangle().x +model.getRectangle().width/2);
        int centerY =(model.getRectangle().y + model.getRectangle().height/2);
        af.rotate(model.getRotation(),centerX,centerY);
        g2D.transform(af);
        return g2D;
    }


}

