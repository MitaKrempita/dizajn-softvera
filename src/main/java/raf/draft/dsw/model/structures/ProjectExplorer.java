package raf.draft.dsw.model.structures;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;

public class ProjectExplorer extends DraftNodeComposite implements IPublisher {
    private static List<ISubscriber> subscribers = new ArrayList<ISubscriber>();

    public ProjectExplorer(String ime, DraftNodeType draftnodetype) {
        super(ime, draftnodetype);
    }

    @Override
    public void addSubscriber(ISubscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println(subscribers);
    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(String subscriberMessage) {
        for (int i=0; i<subscribers.size(); i++) {
            subscribers.get(i).updateSubscribers(subscriberMessage);
        }
        System.out.println(subscribers.size());
    }

}
