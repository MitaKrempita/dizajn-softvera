package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Toilet extends RoomElement implements Prototype {
    public Toilet(String name, DraftNode parent, Point location, Dimension dimension, int rotation) {
        super(name, parent, location, dimension, rotation, Opcije.Toilet);
    }

    @Override
    public Prototype clone() {
        return new Toilet(this.getName(),this.getParent(),this.getLocation(),this.getDimension(),this.getRotation());
    }
}
