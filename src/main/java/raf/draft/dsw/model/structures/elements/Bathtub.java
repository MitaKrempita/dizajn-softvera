package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.painter.BathtubPainter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Bathtub extends RoomElement implements Prototype {

    public Bathtub(String name, DraftNode parent, Point location, Dimension dimension, double rotation) {
        super(name, parent, location, dimension, rotation, Opcije.Bathtub);
        BathtubPainter bathtubPainter = new BathtubPainter(this);
    }

    @Override
    public Prototype clone() {
        return new Bathtub(this.getName(), this.getParent(), this.getLocation(), this.getDimension(), this.getRotation());
    }

}
