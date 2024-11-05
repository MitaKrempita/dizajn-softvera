package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;

public class Building extends DraftNodeComposite {

    public Building(String name, DraftNode parent) {
        super(name,parent, DraftNodeType.BUILDING);
    }


}
