package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.Opcije;
import raf.draft.dsw.model.nodes.DraftNode;

import java.awt.*;
@Getter
@Setter
public abstract class RoomElement extends DraftNode {
    Opcije opcije;
    Point location = new Point();
    Dimension dimension = new Dimension();
    int rotation = 0;

    public RoomElement(String name, DraftNode parent) {
        super(name, parent, DraftNode.DraftNodeType.ROOM_ELEMENT);
    }
    public RoomElement(String name, DraftNode parent, Point location, Dimension dimension, int rotation, Opcije opcije) {
        super(name, parent, DraftNode.DraftNodeType.ROOM_ELEMENT);
        this.location = location;
        this.dimension = dimension;
        this.rotation = rotation;
        this.opcije = opcije;
    }
}

