package raf.draft.dsw.controller.state;

import raf.draft.dsw.gui.swing.tree.RoomView;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public interface State {
    //TODO: add implementations. figure out best arguments for handleClick(...)
    public void handleClick(MouseEvent e);

    public void handleScroll(MouseWheelEvent e);

}

