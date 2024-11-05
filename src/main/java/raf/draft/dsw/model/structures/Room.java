package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;

public class Room extends DraftNode {

    public Room(String name, DraftNode parent) {
        super(name, parent,DraftNodeType.ROOM);
    }

}
