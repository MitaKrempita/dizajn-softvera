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
    private String ime;
    private String autor;
    private String putanjaDoFoldera;


    public Project(String ime, DraftNode parent) {
        super(ime, parent);
    }
}
