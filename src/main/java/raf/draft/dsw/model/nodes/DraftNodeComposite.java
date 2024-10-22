package raf.draft.dsw.model.nodes;

import java.util.ArrayList;
import java.util.List;

public abstract class DraftNodeComposite extends DraftNode {

    private List<Object> children = new ArrayList<>();

    void addChild(DraftNode n) {}
    void removeChild(DraftNode n) {}

}
