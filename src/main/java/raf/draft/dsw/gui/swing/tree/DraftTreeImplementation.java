    package raf.draft.dsw.gui.swing.tree;


    import raf.draft.dsw.Opcije;
    import raf.draft.dsw.model.repository.DraftRoomRepository;
    import raf.draft.dsw.model.repository.factories.BuildingFactory;
    import raf.draft.dsw.model.repository.factories.ProjectFactory;
    import raf.draft.dsw.model.repository.factories.RoomElementFactory;
    import raf.draft.dsw.model.repository.factories.RoomFactory;
    import raf.draft.dsw.model.structures.ProjectExplorer;
    import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
    import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
    import raf.draft.dsw.model.nodes.DraftNode;
    import raf.draft.dsw.model.nodes.DraftNodeComposite;
    import raf.draft.dsw.model.structures.Room;
    import raf.draft.dsw.model.structures.RoomElement;
    import raf.draft.dsw.model.structures.elements.Bathtub;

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
        public DraftNode addChild(DraftTreeItem parent, DraftNode.DraftNodeType draftnodetype) {
            if (parent == null || !(parent.getDraftNode() instanceof DraftNodeComposite))
                return null;
            DraftNode child = createChild(parent.getDraftNode(),draftnodetype);
            if (child == null) {
                return null;
            }

            parent.add(new DraftTreeItem(child));
            ((DraftNodeComposite) parent.getDraftNode()).addChild(child);
            TreePath parentPath = new TreePath(parent.getPath());
            treeView.expandPath(parentPath);
            ((DefaultTreeModel) treeView.getModel()).reload(parent);
            treeView.expandPath(treeView.getSelectionPath());
            SwingUtilities.updateComponentTreeUI(treeView);
            return child;
        }

        @Override
        public DraftNode addElement(DraftTreeItem parent, RoomElement roomElement) {
            if (parent == null || !(parent.getDraftNode() instanceof DraftNodeComposite))
                return null;
            DraftNode child = (DraftNode) roomElement;
            if (child == null) {
                return null;
            }
            parent.add(new DraftTreeItem(child));
            ((DraftNodeComposite) parent.getDraftNode()).addChild(child);
            TreePath parentPath = new TreePath(parent.getPath());
            treeView.expandPath(parentPath);
            ((DefaultTreeModel) treeView.getModel()).reload(parent);
            treeView.expandPath(treeView.getSelectionPath());
            SwingUtilities.updateComponentTreeUI(treeView);

            return child;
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

        }

        @Override
        public DraftTreeItem getSelectedNode() {
            return (DraftTreeItem) treeView.getLastSelectedPathComponent();
        }

        private DraftNode createChild(DraftNode parent, DraftNode.DraftNodeType type) {
            if (type.equals(DraftNode.DraftNodeType.PROJECT))
            {
                DraftRoomRepository projectFactory = new ProjectFactory();
                return projectFactory.nodeFactory("Project",parent);
            }
            else if(type.equals(DraftNode.DraftNodeType.BUILDING))
            {
                DraftRoomRepository buildingFactory = new BuildingFactory();
                return buildingFactory.nodeFactory("Building", parent);
            }
            else if(type.equals(DraftNode.DraftNodeType.ROOM))
            {
                DraftRoomRepository roomFactory = new RoomFactory();
                return roomFactory.nodeFactory("Room", parent);
            }
            return null;
        }

    }
