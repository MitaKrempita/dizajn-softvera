package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class DraftNodeComposite extends DraftNode {

    private List<DraftNode> children = new ArrayList<>();

    public DraftNodeComposite(String ime) {
        super(ime);
    }

    public DraftNodeComposite(String ime, DraftNode parent) {
        super(ime, parent);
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
