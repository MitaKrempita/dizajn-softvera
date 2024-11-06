package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Building extends DraftNodeComposite {
    @Getter @Setter
    private Color color;

    public Building(String ime,Vrsta vrsta) {
        super(ime,vrsta);
        this.color = generateRandomColor();
    }
    public Building(String ime, DraftNode parent,Vrsta vrsta) {
        super(ime,parent,vrsta);
        this.color = generateRandomColor();
    }

    private Color generateRandomColor() {
        Random random = new Random();
        return new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

}
