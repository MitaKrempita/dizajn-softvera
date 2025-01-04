package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.RoomElement;

public interface DraftTree {

    DraftTreeView generateTree(ProjectExplorer projectExplorer);
    DraftNode addChild(DraftTreeItem parent, DraftNode.DraftNodeType draftnodetype);
    void removeChild(DraftTreeItem child);
    DraftTreeItem getSelectedNode();
    DraftNode addElement(DraftTreeItem parent, RoomElement roomElement);
    void updateTreeView();
}
