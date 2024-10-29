package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;

public class Room extends DraftNode {
    public Room(String ime) {
        super(ime);
    }
    public Room(String ime, DraftNode parent) {
        super(ime, parent);
    }
}
