package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;

public interface DraftTree {

    DraftTreeView generateTree(ProjectExplorer projectExplorer);
    void addChild(DraftTreeItem parent, DraftNode.DraftNodeType type);
    void removeChild(DraftTreeItem child);
    DraftTreeItem getSelectedNode();

}
