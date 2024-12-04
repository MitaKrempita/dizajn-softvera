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

@Getter
@Setter
public class Room extends DraftNodeComposite implements IPublisher {
//TODO: da se dodaju elementi u furniture
    public List<RoomElement> furniture = new ArrayList<RoomElement>();
    public Dimension dimension = new Dimension();

    public Room(String name,DraftNode parent) {
        super(name,parent,DraftNodeType.ROOM);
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
