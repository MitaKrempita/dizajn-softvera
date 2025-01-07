package raf.draft.dsw.controller.state;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public interface State {
    public void handleClick(MouseEvent e);

    public void handleScroll(MouseWheelEvent e);

}

