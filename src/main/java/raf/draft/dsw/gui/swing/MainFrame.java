package raf.draft.dsw.gui.swing;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.ActionManager;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.DraftTreeImplementation;
import raf.draft.dsw.model.repository.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;


@Getter
@Setter
public class MainFrame extends JFrame implements ISubscriber {

    public ActionManager actionManager;
    private static MainFrame instanceMainFrame = null;
    private DraftTree draftTree;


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

        draftTree = new DraftTreeImplementation();
       // JTree projectExplorer = draftTree.generateTree(ApplicationFramework.getInstance().);
        JPanel desktop = new JPanel();

       // JScrollPane scroll=new JScrollPane(projectExplorer);
      //  scroll.setMinimumSize(new Dimension(200,150));
        //JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scroll,desktop);
        //getContentPane().add(split,BorderLayout.CENTER);
        //split.setDividerLocation(250);
        //split.setOneTouchExpandable(true);
    }

    @Override
    public void update(String subscriberMessage) {
        JOptionPane.showMessageDialog(null, subscriberMessage);
    }
}
