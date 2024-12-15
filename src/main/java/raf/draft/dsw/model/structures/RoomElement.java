package raf.draft.dsw.model.structures;

import com.sun.tools.javac.Main;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.*;
import java.awt.*;
@Getter
@Setter
public abstract class RoomElement extends DraftNode {
    private Opcije opcije;
    private Point location = new Point();
    private Dimension dimension = new Dimension();
    private double rotation = 0;
    private Rectangle rectangle;
    private boolean isSelected;
    private RoomView selectedTab;

    public RoomElement(String name, DraftNode parent) {
        super(name, parent, DraftNode.DraftNodeType.ROOM_ELEMENT);
    }
    public RoomElement(String name, DraftNode parent, Point location, Dimension dimension, double rotation, Opcije opcije) {
        super(name, parent, DraftNode.DraftNodeType.ROOM_ELEMENT);
        this.location = location;
        this.dimension = dimension;
        this.rotation = rotation;
        this.opcije = opcije;
        this.isSelected = false;
        selectedTab = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();

    }
    public void refreshRectangle() {
        rectangle = new Rectangle(
                (int) (getLocation().x * selectedTab.getZoomFactor()),
                (int) (getLocation().y *selectedTab.getZoomFactor()),
                (int) ((getDimension().width*selectedTab.getZoomFactor())/selectedTab.getRazlikaWid()),
                (int) ((getDimension().height*selectedTab.getZoomFactor())/selectedTab.getRazlikaHei()));
    }

}

