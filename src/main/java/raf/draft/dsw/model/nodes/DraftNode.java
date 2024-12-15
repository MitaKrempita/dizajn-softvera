package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class DraftNode {
    private String name;
    private DraftNodeType DraftNodeType;
    private DraftNode parent;

    public DraftNode(String name, DraftNodeType DraftNodeType) {
        this.name = name;
        this.parent = this;
        this.DraftNodeType = DraftNodeType;
    }
    public DraftNode(String name, DraftNode parent,DraftNodeType DraftNodeType) {
        this.name = name;
        this.parent = parent;
        this.DraftNodeType = DraftNodeType;
    }

    public enum DraftNodeType
    {
        PROJECT_EXPLORER,
        PROJECT,
        BUILDING,
        ROOM,
        ROOM_ELEMENT

    }

}
