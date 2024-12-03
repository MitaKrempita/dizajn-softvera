package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class WashingMachine extends RoomElement implements Prototype {
    public WashingMachine(String name, DraftNode parent, Point location, Dimension dimension, int rotation) {
        super(name, parent, location, dimension, rotation, Opcije.WashingMachine);
    }

    @Override
    public Prototype clone() {
        return new WashingMachine(this.getName(),this.getParent(),this.getLocation(),this.getDimension(),this.getRotation());
    }
}
