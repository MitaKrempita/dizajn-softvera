package raf.draft.dsw.model.repository.factories;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.repository.DraftRoomRepository;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.RoomElement;

public class RoomElementFactory implements DraftRoomRepository {

    private static int counter = 1;

    @Override
    public DraftNode nodeFactory(String name, DraftNode parent) {
        return new RoomElement(name + (counter++), parent) {};
    }


    @Override
    public ProjectExplorer getProjectExplorer() {
        return null;
    }
}
