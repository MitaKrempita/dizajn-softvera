package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;

public interface DraftTree {

    DraftTreeView generateTree(ProjectExplorer projectExplorer);
    DraftNode addChild(DraftTreeItem parent, DraftNode.Vrsta vrsta);
    void removeChild(DraftTreeItem child);
    DraftTreeItem getSelectedNode();

}
