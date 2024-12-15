package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.painter.ClosetPainter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Closet extends RoomElement implements Prototype {

    private static int counter = 0;

    public Closet(String name, DraftNode parent, Point location, Dimension dimension, double rotation) {
        super(name + (counter++), parent, location, dimension, rotation, Opcije.Closet);
        ClosetPainter closetPainter = new ClosetPainter(this);
    }

    @Override
    public Prototype clone() {
        return new Closet(this.getName()+"-",this.getParent(),this.getLocation(),this.getDimension(),this.getRotation());
    }
}
