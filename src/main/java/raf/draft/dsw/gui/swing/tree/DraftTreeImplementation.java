    package raf.draft.dsw.gui.swing.tree;


    import raf.draft.dsw.model.structures.Building;
    import raf.draft.dsw.model.structures.Project;
    import raf.draft.dsw.model.structures.ProjectExplorer;
    import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
    import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
    import raf.draft.dsw.model.nodes.DraftNode;
    import raf.draft.dsw.model.nodes.DraftNodeComposite;
    import raf.draft.dsw.model.structures.Room;

    import javax.swing.*;
    import javax.swing.tree.DefaultTreeModel;
    import javax.swing.tree.TreePath;
    import java.util.Random;

    public class DraftTreeImplementation implements DraftTree {

        private DraftTreeView treeView;
        private DefaultTreeModel treeModel;

        @Override
        public DraftTreeView generateTree(ProjectExplorer projectExplorer) {
            DraftTreeItem root = new DraftTreeItem(projectExplorer);
            treeModel = new DefaultTreeModel(root);
            treeView = new DraftTreeView(treeModel);
            return treeView;
        }

        @Override
        public void addChild(DraftTreeItem parent, DraftNode.Vrsta vrsta) {
            if (parent == null || !(parent.getDraftNode() instanceof DraftNodeComposite))
                return;
            System.out.println("proso prvi");
            DraftNode child = createChild(parent.getDraftNode(),vrsta);
            if (child == null) {
                return;
            }
            System.out.println("proso drugi");

            parent.add(new DraftTreeItem(child));
            ((DraftNodeComposite) parent.getDraftNode()).addChild(child);
            TreePath parentPath = new TreePath(parent.getPath());
            treeView.expandPath(parentPath);
            ((DefaultTreeModel) treeView.getModel()).reload(parent);
            treeView.expandPath(treeView.getSelectionPath());
            SwingUtilities.updateComponentTreeUI(treeView);
            System.out.println("TreeView updated");
        }

        @Override
        public void removeChild(DraftTreeItem child) {
            if (child == null || child.getParent() == null) {
                return;
            }

            DraftTreeItem parent = (DraftTreeItem) child.getParent();
            parent.remove(child);


            if (parent.getDraftNode() instanceof DraftNodeComposite) {
                ((DraftNodeComposite) parent.getDraftNode()).removeChild(child.getDraftNode());
            }


            treeView.expandPath(treeView.getSelectionPath());
            SwingUtilities.updateComponentTreeUI(treeView);
            System.out.println("TreeView updated");

        }

        @Override
        public DraftTreeItem getSelectedNode() {
            return (DraftTreeItem) treeView.getLastSelectedPathComponent();
        }


        // TODO add project name counter/map
        private DraftNode createChild(DraftNode parent, DraftNode.Vrsta vrsta) {
            if (vrsta == DraftNode.Vrsta.Projekat) {
                return new Project("Project" + new Random().nextInt(100), parent, DraftNode.Vrsta.Projekat);
            }
            else if(vrsta == DraftNode.Vrsta.Soba)
            {
                return new Room("Room" + new Random().nextInt(100), parent,DraftNode.Vrsta.Soba);
            }
            else if(vrsta == DraftNode.Vrsta.Zgrada)
            {
                return new Building("Zgrada" + new Random().nextInt(100), parent, DraftNode.Vrsta.Zgrada);
            }
            return null;
        }

    }
