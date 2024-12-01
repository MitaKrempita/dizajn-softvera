package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class DraftNodeComposite extends DraftNode implements IPublisher {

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
            notifySubscribers("Added child: " + n.getName());
        }
    }
    public void removeChild(DraftNode n) {
        if(children.contains(n)) {
            children.remove(n);
            notifySubscribers("Removed child: " + n.getName());
        }
    }
    public void updateProjectNode(DraftNode n) {
        notifySubscribers("Updated project node: " + n.getName());
    }



}
