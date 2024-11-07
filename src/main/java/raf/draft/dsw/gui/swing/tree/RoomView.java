package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;

public class RoomView extends JPanel implements ISubscriber {
    private JTabbedPane tabovi;

    public RoomView(JTabbedPane tabovi) {
        this.tabovi = tabovi;
    }

    @Override
    public void update(String subscriberMessage) {
        // Osvježavanje soba u tabovima na osnovu promene
        System.out.println("RoomView update: " + subscriberMessage);
    }
}
