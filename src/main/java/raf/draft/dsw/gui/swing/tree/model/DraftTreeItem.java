package raf.draft.dsw.gui.swing.tree.model;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.tree.DefaultMutableTreeNode;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class DraftTreeItem extends DefaultMutableTreeNode{

    @Getter
    private DraftNode draftNode;
    List<ISubscriber> subscribers = new ArrayList<>();


    public DraftTreeItem(DraftNode draftNode) {
        this.draftNode = draftNode;
    }
    


    @Override
    public String toString() {
        return draftNode.getIme();
    }

    public void setName(String name) {
        this.draftNode.setIme(name);
    }
    public List<DraftTreeItem> getChildren() {
        List<DraftTreeItem> children = new ArrayList<>();
        for (int i = 0; i < this.getChildCount(); i++) {
            children.add((DraftTreeItem) this.getChildAt(i));
        }
        return children;
    }
    public void addChild(DraftTreeItem child) {
        this.add(child);
    }

    public void removeChild(DraftTreeItem child) {
        this.remove(child);
    }
}
