package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;

public class Room extends DraftNode {
    public Room(String ime,Vrsta vrsta) {
        super(ime,vrsta);
    }
    public Room(String ime, DraftNode parent, Vrsta vrsta) {
        super(ime, parent, vrsta);
    }
}
