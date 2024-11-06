package raf.draft.dsw.gui.swing;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.ActionManager;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.CustomJPanel;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.DraftTreeImplementation;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.List;


@Getter
@Setter
public class MainFrame extends JFrame implements ISubscriber {

    public ActionManager actionManager;
    private static MainFrame instanceMainFrame = null;
    private DraftTree draftTree;
    private JTabbedPane tabbedPane;
    private JLabel projectLabel;
    private JTabbedPane tabovi = new JTabbedPane();






    public static MainFrame getInstance() {
        if(instanceMainFrame == null) {
            instanceMainFrame = new MainFrame();
            instanceMainFrame.initialize();
        }
        return instanceMainFrame;
    }

    private MainFrame(){
        this.actionManager = new ActionManager();
        this.draftTree = new DraftTreeImplementation();
        this.tabbedPane = new JTabbedPane();
        this.projectLabel = new JLabel();
    }

    private void initialize() {

        JLabel labela = new JLabel();


        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth / 2, screenHeight / 2);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("DraftRoom");

        MyMenuBar menu = new MyMenuBar(actionManager);
        setJMenuBar(menu);

        MyToolBar toolBar = new MyToolBar(actionManager);
        add(toolBar, BorderLayout.NORTH);


        // TODO Add JTabbedPane for projects and their children
        JTree projectExplorer = draftTree.generateTree(ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer());
        projectExplorer.setToggleClickCount(99999999);

        JScrollPane scroll = new JScrollPane(projectExplorer);
        scroll.setMinimumSize(new Dimension(200, 150));
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, tabovi);
        getContentPane().add(split, BorderLayout.CENTER);
        split.setDividerLocation(250);
        split.setOneTouchExpandable(true);

        projectExplorer.addMouseListener(new MouseAdapter() {
            private long lastClickTime = 0;

            @Override
            public void mouseClicked(MouseEvent e) {
                int row = projectExplorer.getClosestRowForLocation(e.getX(), e.getY());
                TreePath path = projectExplorer.getPathForRow(row);
                if (path != null) {
                    long clickTime = new Date().getTime();
                    if (e.getClickCount() == 2) {
                        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();

                            if (selected.getDraftNode().vrsta == DraftNode.Vrsta.Zgrada && !projectExplorer.isExpanded(path)) {
                                Color buildingColor = ((Building) selected.getDraftNode()).getColor();

                                for (int i = 0; i < selected.getChildCount(); i++) {
                                    DraftTreeItem dete = (DraftTreeItem) selected.getChildAt(i);
                                    String tabIme = dete.getDraftNode().getIme();
                                    if (!daLiVecPostojiTab(tabIme)) {
                                        CustomJPanel tab = new CustomJPanel((Building)selected.getDraftNode());
                                        tab.add(new JLabel(tabIme));
                                        tabovi.addTab(tabIme, tab);
                                        tabovi.setBackgroundAt(i, buildingColor);


                                    }

                                }
                                for (int i = 0; i < tabovi.getTabCount(); i++)
                                {
                                     Component component = tabovi.getComponentAt(i);
                                     CustomJPanel jp = (CustomJPanel) component;
                                    //   paneli.get(i).setBackground(diksoneri.get(paneli.get(i)));
                                    tabovi.setBackgroundAt(i, jp.otac.getColor());
                                }
                            }
                        if (selected.getDraftNode().vrsta == DraftNode.Vrsta.Soba && !projectExplorer.isExpanded(path)) {
                            if(!daLiVecPostojiTab(selected.getDraftNode().getIme())) {
                                JPanel tab = new JPanel();
                                tab.add(new JLabel("" + selected.getDraftNode().getIme()), selected);
                                tabovi.addTab("" + selected.getDraftNode().getIme(), tab);
                            }
                        }

                        if (projectExplorer.isExpanded(path)) {
                            collapseAllNodes(projectExplorer, path);
                        } else{
                            expandAllNodes(projectExplorer, path);
                        }

                    }
                    lastClickTime = clickTime;
                }
            }


        });

    }



    private static void expandAllNodes(JTree tree, TreePath parent) {
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) parent.getLastPathComponent();
            tree.expandPath(parent);



        for (int i = 0; i < node.getChildCount(); i++) {
            DefaultMutableTreeNode childNode = (DefaultMutableTreeNode) node.getChildAt(i);
            TreePath childPath = parent.pathByAddingChild(childNode);
            expandAllNodes(tree, childPath);
        }
    }
    private Boolean daLiVecPostojiTab(String ime)
    {
        for (int i=0;i<tabovi.getTabCount();i++) {
            if(tabovi.getTitleAt(i).equals(ime))
            {
                return true;
            }
        }
        return false;
    }


    //TODO namestiti da se kolepsuje na tacan node koji je odabran ne sve
    public static void collapseAllNodes(JTree tree, TreePath parent) {
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) parent.getLastPathComponent();

        for(int i = tree.getRowCount()-node.getDepth() ; i >= 0; i--){
            tree.collapseRow(i);
        }
    }




    @Override
    public void update(String subscriberMessage) {
        JOptionPane.showMessageDialog(null, subscriberMessage);
    }
}
