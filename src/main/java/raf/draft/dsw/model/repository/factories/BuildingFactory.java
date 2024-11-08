package raf.draft.dsw.model.repository.factories;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.repository.DraftRoomRepository;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.ProjectExplorer;

public class BuildingFactory implements DraftRoomRepository{


    @Override
    public DraftNode nodeFactory(String name, DraftNode parent) {
        return new Building(name, parent);
    }


    @Override
    public ProjectExplorer getProjectExplorer() {
        return null;
    }

    @Override
    public void addChild(DraftNodeComposite parent, DraftNode child) {

    }


}
