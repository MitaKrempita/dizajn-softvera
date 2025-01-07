package raf.draft.dsw.model.structures;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.Opcije;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.elements.*;

import java.awt.*;
@Getter
@Setter

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "opcije"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Bed.class, name = "Bed"),
        @JsonSubTypes.Type(value = Bathtub.class, name = "Bathtub"),
        @JsonSubTypes.Type(value = Boiler.class, name = "Boiler"),
        @JsonSubTypes.Type(value = Closet.class, name = "Closet"),
        @JsonSubTypes.Type(value = Door.class, name = "Door"),
        @JsonSubTypes.Type(value = Sink.class, name = "Sink"),
        @JsonSubTypes.Type(value = Table.class, name = "Table"),
        @JsonSubTypes.Type(value = Toilet.class, name = "Toilet"),
})
public abstract class RoomElement extends DraftNode {
    private Opcije opcije;
    private Point location = new Point();
    private Dimension dimension = new Dimension();
    private double rotation = 0;
    private Rectangle rectangle;
    private boolean isSelected;

    private RoomView selectedTab;
    private Point startLocation;
    private Point endLocation;
    private Dimension startDimension;
    private Dimension endDimension;

    public RoomElement(String name, DraftNode parent) {
        super(name, parent, DraftNode.DraftNodeType.ROOM_ELEMENT);
    }
    public RoomElement(String name, DraftNode parent, Point location, Dimension dimension, double rotation, Opcije opcije) {
        super(name, parent, DraftNode.DraftNodeType.ROOM_ELEMENT);
        //System.out.println("USO ODJE");
        this.location = location;
        this.dimension = dimension;
        this.rotation = rotation;
        this.opcije = opcije;
        this.isSelected = false;
        selectedTab = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();
        this.startLocation = location;
        this.endLocation = location;
        this.startDimension = dimension;
        this.endDimension = dimension;
    }
    public void refreshRectangle() {
        rectangle = new Rectangle(
                (int) (getLocation().x * selectedTab.getZoomFactor()),
                (int) (getLocation().y *selectedTab.getZoomFactor()),
                (int) ((getDimension().width*selectedTab.getZoomFactor())/selectedTab.getRazlikaWid()),
                (int) ((getDimension().height*selectedTab.getZoomFactor())/selectedTab.getRazlikaHei()));
    }

}

