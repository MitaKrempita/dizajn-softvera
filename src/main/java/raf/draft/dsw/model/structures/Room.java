package raf.draft.dsw.model.structures;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNode;

public class Room extends DraftNode implements IPublisher {
    public Room(String ime,Vrsta vrsta) {
        super(ime,vrsta);
    }
    public Room(String ime, DraftNode parent, Vrsta vrsta,String imeAutora) {
        super(ime, parent, vrsta,imeAutora);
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
