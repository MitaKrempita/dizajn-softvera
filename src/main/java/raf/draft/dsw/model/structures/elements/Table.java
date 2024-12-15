package raf.draft.dsw.model.structures.elements;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.painter.TablePainter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Table extends RoomElement implements Prototype {

    private static int counter = 0;

    public Table(String name, DraftNode parent, Point location, Dimension dimension, double rotation) {
        super(name + (counter++), parent, location, dimension, rotation, Opcije.Table);
        TablePainter tablePainter = new TablePainter(this);
    }

    @Override
    public Prototype clone() {
        return new Table(this.getName()+"-",this.getParent(),this.getLocation(),this.getDimension(),this.getRotation());
    }
}
