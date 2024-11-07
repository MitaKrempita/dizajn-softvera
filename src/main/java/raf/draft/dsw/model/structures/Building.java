package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Building extends DraftNodeComposite implements IPublisher {
    @Getter @Setter
    private Color color;

    public Building(String ime,Vrsta vrsta) {
        super(ime,vrsta);
        this.color = generateRandomColor();
    }
    public Building(String ime, DraftNode parent,Vrsta vrsta,String imeAutora) {
        super(ime,parent,vrsta,imeAutora);
        this.color = generateRandomColor();
    }

    private Color generateRandomColor() {
        Random random = new Random();
        return new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

    @Override
    public void addSubscriber(ISubscriber subscriber) {

    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {

    }

    @Override
    public void notifySubscribers(String subscriberMessage) {

    }
}
