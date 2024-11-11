package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.controller.observer.ISubscriber;

import javax.swing.*;
import java.awt.*;

public class ProjectView extends JPanel implements ISubscriber {
    private JLabel projectLabel;
    private JLabel objekatLabel;
    private JLabel autorLabel;

    public ProjectView(JLabel projectLabel, JLabel objekatLabel, JLabel autorLabel) {
        this.projectLabel = projectLabel;
        this.objekatLabel = objekatLabel;
        this.autorLabel = autorLabel;
    }

    @Override
    public void updateSubscribers(String subscriberMessage) {
        System.out.println("ProjectView update: " + subscriberMessage);
    }
}



