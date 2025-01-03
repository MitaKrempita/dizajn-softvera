package raf.draft.dsw.model.structures.elements;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.painter.DoorPainter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;

public class Door extends RoomElement implements Prototype {

    private static int counter = 0;
    @JsonCreator
    public Door(@JsonProperty("name") String name,
                @JsonProperty("parent") DraftNode parent,
                @JsonProperty("location") Point location,
                @JsonProperty("dimension") Dimension dimension,
                @JsonProperty("rotation") double rotation
    )  {
        super(name + (counter++), parent, location, dimension, rotation, Opcije.Door);
        DoorPainter doorPainter = new DoorPainter(this);
    }

    @Override
    public Prototype clone() {
        return new Door(this.getName()+"-",this.getParent(),this.getLocation(),this.getDimension(),this.getRotation());
    }
}
