package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class DraftNode {
    public Vrsta vrsta;
    private String ime;
    private DraftNode parent;
    private String imeAutora;

    public DraftNode(String ime, Vrsta vrsta) {
        this.ime = ime;
        this.parent = this;
        this.vrsta = vrsta;
    }
    public DraftNode(String ime, DraftNode parent,Vrsta vrsta,String imeAutora) {
        this.ime = ime;
        this.parent = parent;
        this.vrsta = vrsta;
        this.imeAutora = new String();
    }

    public enum Vrsta
    {
        ProjectExplorer,
        Projekat,
        Soba,
        Zgrada
    }

}
