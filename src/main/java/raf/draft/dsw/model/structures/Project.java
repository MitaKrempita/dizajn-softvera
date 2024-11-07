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
    private String autor;
    private String putanjaDoFoldera; // Getter i setter za putanju
    @Setter
    @Getter
    private String path;  // Putanja projekta


    public Project(String ime, DraftNode parent,Vrsta vrsta,String imeAutora) {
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
