package raf.draft.dsw.model.repository;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;


public interface DraftRoomRepository {
    public ProjectExplorer getProjectExplorer();
    void addChild(DraftNodeComposite parent, DraftNode child);

    DraftNode nodeFactory(String name, DraftNode parent);

}
