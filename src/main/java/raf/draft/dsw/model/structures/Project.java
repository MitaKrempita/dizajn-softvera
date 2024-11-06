package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Project extends DraftNodeComposite {
    private String author;
    private String filePath;

    public Project(String name, DraftNode parent) {
        super(name, parent, DraftNodeType.PROJECT);
    }
    public Project(String name, DraftNode parent, String author, String filePath) {
        super(name,parent, DraftNodeType.PROJECT);
        this.author = author;
        this.filePath = filePath;
    }

    @Override
    public void addChild(DraftNode child) {
        if((child instanceof Room || child instanceof Building) && !(getChildren().contains(child))){
            getChildren().add(child);
        }
    }

}
