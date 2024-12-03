package raf.draft.dsw.model.structures;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Room extends DraftNodeComposite implements IPublisher {

    public List<RoomElement> furniture = new ArrayList<RoomElement>();
    public Dimension dimension = new Dimension();

    public Room(String name,DraftNode parent) {
        super(name,parent,DraftNodeType.ROOM);
    }

    @Override
    public void addChild(DraftNode n) {
        super.addChild(n);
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
