package raf.draft.dsw.model.repository.factories;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.repository.DraftRoomRepository;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;

public class RoomFactory implements DraftRoomRepository {

    @Override
    public DraftNode nodeFactory(String name, DraftNode parent) {
        return new Room(name, parent);
    }

    @Override
    public void addChild(DraftNodeComposite parent, DraftNode child) {

    }


    @Override
    public ProjectExplorer getProjectExplorer() {
        return null;
    }


}
