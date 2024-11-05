package raf.draft.dsw.model.repository;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;

public class DraftRoomExplorerImplementation implements DraftRoomRepository {
    private ProjectExplorer projectExplorer;

    public DraftRoomExplorerImplementation() {
        this.projectExplorer = new ProjectExplorer("Project Explorer", DraftNode.Vrsta.ProjectExplorer);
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
