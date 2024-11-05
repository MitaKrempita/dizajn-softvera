package raf.draft.dsw.model.repository;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;

public class DraftRoomExplorerImplementation implements DraftRoomRepository{
    private final ProjectExplorer projectExplorer;

    public DraftRoomExplorerImplementation() {
        this.projectExplorer = (ProjectExplorer) nodeFactory("Project Explorer",null);
    }

    @Override
    public DraftNode nodeFactory(String name, DraftNode parent) {
        return new ProjectExplorer(name, DraftNode.DraftNodeType.PROJECT_EXPLORER);
    }

    @Override
    public ProjectExplorer getProjectExplorer() {
        return projectExplorer;
    }

    @Override
    public void addChild(DraftNodeComposite parent, DraftNode child) {
        parent.addChild(child);
    }

}
