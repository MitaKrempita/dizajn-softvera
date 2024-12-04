package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Project extends DraftNodeComposite implements IPublisher {
    private String author;
    private String filePath;
    private static int counter = 1;

    public Project(String name, DraftNode parent) {
        super(name, parent, DraftNodeType.PROJECT);
    }

    public Project(String name, DraftNode parent, String author, String filePath) {
        super(name,parent, DraftNodeType.PROJECT);
        this.author = author;
        this.filePath = filePath;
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
