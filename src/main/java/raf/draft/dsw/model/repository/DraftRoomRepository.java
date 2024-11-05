package raf.draft.dsw.model.repository;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.*;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;


public interface DraftRoomRepository {
   public ProjectExplorer getProjectExplorer();
    void addChild(DraftNodeComposite parent, DraftNode child);
}
