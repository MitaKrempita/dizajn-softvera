package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.painter.DoorPainter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Door extends RoomElement implements Prototype {
    public Door(String name, DraftNode parent, Point location, Dimension dimension, double rotation) {
        super(name, parent, location, dimension, rotation, Opcije.Door);
        DoorPainter doorPainter = new DoorPainter(this);
    }

    @Override
    public Prototype clone() {
        return new Door(this.getName(),this.getParent(),this.getLocation(),this.getDimension(),this.getRotation());
    }
}
