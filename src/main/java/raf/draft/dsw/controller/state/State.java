package raf.draft.dsw.controller.state;

import raf.draft.dsw.gui.swing.tree.RoomView;

import java.awt.*;
import java.awt.event.MouseEvent;

public interface State {
    //TODO: add implementations
    public void handleClick(RoomView roomView, Point point);
}
