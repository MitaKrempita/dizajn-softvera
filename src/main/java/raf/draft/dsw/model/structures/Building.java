package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;

public class Building extends DraftNodeComposite {

    public Building(String ime,Vrsta vrsta) {
        super(ime,vrsta);
    }
    public Building(String ime, DraftNode parent,Vrsta vrsta) {
        super(ime,parent,vrsta);
    }
}
