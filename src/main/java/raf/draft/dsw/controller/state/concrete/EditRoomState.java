    package raf.draft.dsw.controller.state.concrete;

    import raf.draft.dsw.controller.state.State;
    import raf.draft.dsw.gui.swing.MainFrame;

    import raf.draft.dsw.gui.swing.tree.RoomView;

    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.MouseEvent;
    import java.awt.event.MouseWheelEvent;

    public class EditRoomState implements State {
        private JTabbedPane tabovi;
        private RoomView selectedTab;

        @Override
        public void handleClick(MouseEvent e) {
            System.out.println("Uso u roomState");
            tabovi = MainFrame.getInstance().getTabovi();
            selectedTab = (RoomView) tabovi.getSelectedComponent();
                    selectedTab.setNovajlija(false);
            }

        @Override
        public void handleScroll(MouseWheelEvent e) {

        }
    }
