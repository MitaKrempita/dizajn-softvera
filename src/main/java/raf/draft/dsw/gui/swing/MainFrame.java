package raf.draft.dsw.gui.swing;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.ActionManager;
import raf.draft.dsw.controller.observer.ISubscriber;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;


@Getter
@Setter
public class MainFrame extends JFrame implements ISubscriber {

    public ActionManager actionManager;
    private static MainFrame instanceMainFrame = null;


    public static MainFrame getInstance() {
        if(instanceMainFrame == null)
            instanceMainFrame = new MainFrame();

        return instanceMainFrame;
    }
    private MainFrame(){
        initialize();
    }

    private void initialize(){
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth / 2, screenHeight / 2);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("DraftRoom");

        ActionManager actionManager = new ActionManager();

        MyMenuBar menu = new MyMenuBar(actionManager);
        setJMenuBar(menu);

        MyToolBar toolBar = new MyToolBar(actionManager);
        add(toolBar, BorderLayout.NORTH);
    }

    @Override
    public void update(String subscriberMessage) {
        JOptionPane.showMessageDialog(null, subscriberMessage);
    }
}
