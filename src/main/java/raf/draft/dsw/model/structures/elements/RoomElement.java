package raf.draft.dsw.model.structures.elements;

public abstract class RoomElement {

    int x,y,width,height;

    public RoomElement(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
}
