package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class DraftNodeComposite extends DraftNode {

    private List<DraftNode> children = new ArrayList<>();

    public DraftNodeComposite(String name,DraftNodeType DraftNodeType) {
        super(name,DraftNodeType);
    }

    public DraftNodeComposite(String name, DraftNode parent,DraftNodeType DraftNodeType) {
        super(name, parent, DraftNodeType);
    }

    public void addChild(DraftNode n) {
        if(!children.contains(n)) {
            children.add(n);
        }
    }
    public void removeChild(DraftNode n) {
        if(children.contains(n)) {
            children.remove(n);
        }
    }



}
