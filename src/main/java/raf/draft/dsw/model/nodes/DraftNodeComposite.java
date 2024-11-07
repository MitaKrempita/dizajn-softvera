package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class DraftNodeComposite extends DraftNode {

    private List<DraftNode> children = new ArrayList<>();

    public DraftNodeComposite(String ime,Vrsta vrsta) {
        super(ime,vrsta);
    }

    public DraftNodeComposite(String ime, DraftNode parent,Vrsta vrsta,String imeAutora) {
        super(ime, parent, vrsta,imeAutora);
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
