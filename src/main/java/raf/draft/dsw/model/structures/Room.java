package raf.draft.dsw.model.structures;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.observer.IPublisher;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Room extends DraftNodeComposite implements IPublisher {
    public List<RoomElement> furniture = new ArrayList<RoomElement>();
    public Dimension dimension = new Dimension();
    public Point location = new Point();
    private static List<ISubscriber> subscribers = new ArrayList<ISubscriber>();
    private boolean changed;
    private String filePath;


    public Room(String name,DraftNode parent) {
        super(name,parent,DraftNodeType.ROOM);

    }
    public Room() {
        super("default", null, DraftNodeType.ROOM);
        System.out.println(this);
        System.out.println(this.getDimension() +""+ this.getFurniture() +""+ this.getLocation());
    }



    public void addChild(RoomElement n) {
        System.out.println("Odje sam: "+n);
        furniture.add(n);
        DraftTreeItem current = MainFrame.getInstance().getDraftTree().getSelectedNode();
        MainFrame.getInstance().getDraftTree().addElement(current,n);
        notifySubscribers("Repaint");
    }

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
        for(ISubscriber subscriber : subscribers) {
            subscriber.updateSubscriber(subscriberMessage);
        }
    }

}
