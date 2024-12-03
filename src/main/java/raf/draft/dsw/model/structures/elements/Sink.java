package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Sink extends RoomElement implements Prototype {
    public Sink(String name, DraftNode parent, Point location, Dimension dimension, int rotation) {
        super(name, parent, location, dimension, rotation, Opcije.Sink);
    }

    @Override
    public Prototype clone() {
        return new Sink(this.getName(),this.getParent(),this.getLocation(),this.getDimension(),this.getRotation());
    }
}
