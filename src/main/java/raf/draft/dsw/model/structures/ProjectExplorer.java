package raf.draft.dsw.model.structures;

import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;

public class ProjectExplorer extends DraftNodeComposite implements IPublisher {
    private List<ISubscriber> subscribers = new ArrayList<>();


    @Override
    public void addSubscriber(ISubscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(String subscriberMessage) {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update(subscriberMessage);
        }
    }
    public void nekaPromenaUProjektu() {
        notifySubscribers("Promena u ProjectExplorer-u!");
    }
    public ProjectExplorer(String ime, DraftNodeType draftnodetype) {
        super(ime, draftnodetype);
    }
}
