package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.painter.BathtubPainter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Bathtub extends RoomElement implements Prototype {

    private static int counter = 0;

    public Bathtub(String name, DraftNode parent, Point location, Dimension dimension, double rotation) {
        super(name + (counter++), parent, location, dimension, rotation, Opcije.Bathtub);
        BathtubPainter bathtubPainter = new BathtubPainter(this);
    }

    @Override
    public Prototype clone() {
        return new Bathtub(this.getName()+"-", this.getParent(), this.getLocation(), this.getDimension(), this.getRotation());
    }

}
