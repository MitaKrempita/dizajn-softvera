package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.painter.ToiletPainter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Toilet extends RoomElement implements Prototype {

    private static int counter = 0;

    public Toilet(String name, DraftNode parent, Point location, Dimension dimension, double rotation) {
        super(name + (counter++), parent, location, dimension, rotation, Opcije.Toilet);
        ToiletPainter toiletPainter = new ToiletPainter(this);
    }

    @Override
    public Prototype clone() {
        return new Toilet(this.getName() +"-",this.getParent(),this.getLocation(),this.getDimension(),this.getRotation());
    }
}
