    package raf.draft.dsw.controller.state.concrete;

    import raf.draft.dsw.controller.state.State;
    import raf.draft.dsw.gui.swing.MainFrame;
    import raf.draft.dsw.gui.swing.tree.CustomJPanel;
    import raf.draft.dsw.gui.swing.tree.RoomView;

    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.MouseEvent;
    import java.awt.event.MouseWheelEvent;

    public class EditRoomState implements State {
        private JTabbedPane tabovi;
        private CustomJPanel selectedTab;

        @Override
        public void handleClick(MouseEvent e) {
            System.out.println("Uso u roomState");
            tabovi = MainFrame.getInstance().getTabovi();
            Component selectedComponent = tabovi.getSelectedComponent();

            if (selectedComponent instanceof JScrollPane) {
                JScrollPane scrollPane = (JScrollPane) selectedComponent;
                Component viewportComponent = scrollPane.getViewport().getView();

                if (viewportComponent instanceof CustomJPanel) {
                    selectedTab = (CustomJPanel) viewportComponent;
                    selectedTab.setNovajlija(false);
                }
            }
        }


        @Override
        public void handleScroll(MouseWheelEvent e) {

        }
    }
