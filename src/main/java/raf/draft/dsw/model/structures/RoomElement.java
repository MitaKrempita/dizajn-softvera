package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.model.nodes.DraftNode;

import javax.swing.*;
import java.awt.*;
@Getter
@Setter
public abstract class RoomElement extends DraftNode {
    Opcije opcije;
    Point location = new Point();
    Dimension dimension = new Dimension();
    double rotation = 0;
    Rectangle rectangle;
    boolean isSelected;
    CustomJPanel selectedTab;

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
        Component selectedComponent = MainFrame.getInstance().getTabovi().getSelectedComponent();

        if (selectedComponent instanceof JScrollPane) {
            JScrollPane scrollPane = (JScrollPane) selectedComponent;
            selectedTab = (CustomJPanel) scrollPane.getViewport().getView();
        } else if (selectedComponent instanceof CustomJPanel) {
            selectedTab = (CustomJPanel) selectedComponent;
        } else {
            throw new IllegalStateException("Selected component is not a JScrollPane or CustomJPanel.");
        }
    }
    public void refreshRectangle() {
        rectangle = new Rectangle(
                (int) (getLocation().x * selectedTab.getZoomFactor()),
                (int) (getLocation().y *selectedTab.getZoomFactor()),
                (int) ((getDimension().width*selectedTab.getZoomFactor())/selectedTab.getRazlikaWid()),
                (int) ((getDimension().height*selectedTab.getZoomFactor())/selectedTab.getRazlikaHei()));
    }
}

