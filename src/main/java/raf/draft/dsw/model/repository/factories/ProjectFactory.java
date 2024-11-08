package raf.draft.dsw.model.repository.factories;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.repository.DraftRoomRepository;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;

public class ProjectFactory implements DraftRoomRepository {


    @Override
    public DraftNode nodeFactory(String name, DraftNode parent) {
        return new Project(name, parent);
    }

    @Override
    public void addChild(DraftNodeComposite parent, DraftNode child) {

    }


    @Override
    public ProjectExplorer getProjectExplorer() {
        return null;
    }

}
