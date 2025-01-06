package raf.draft.dsw.gui.swing;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.ActionManager;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.*;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Date;


@Getter
@Setter
public class MainFrame extends JFrame implements ISubscriber {

    public ActionManager actionManager;
    private static MainFrame instanceMainFrame = null;
    private DraftTree draftTree;
    private JTabbedPane tabbedPane;
    private JLabel projectLabel, autorLabel, objekatLabel;
    private JTabbedPane tabovi = new JTabbedPane();
    private ProjectView projectView;
    private RoomView roomView;


    private MainFrame() {
        this.actionManager = new ActionManager();
        this.draftTree = new DraftTreeImplementation();
        this.tabbedPane = new JTabbedPane();
        this.projectLabel = new JLabel("Putanja Projekta:");
        this.autorLabel = new JLabel("Autor:");
        this.objekatLabel = new JLabel("Objekat:");
        this.projectView = new ProjectView(projectLabel,objekatLabel,autorLabel);
        this.roomView = new RoomView(tabovi);

    }

    public static MainFrame getInstance() {
        if (instanceMainFrame == null) {
            instanceMainFrame = new MainFrame();
            instanceMainFrame.initialize();
        }
        return instanceMainFrame;
    }

    private void initialize() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        JPanel paneliLabeli = new JPanel(new GridLayout(2, 2, 10, 0));
        StateBar statePanel = new StateBar(actionManager);
        JPanel desni = new JPanel(new BorderLayout());
        paneliLabeli.add(projectLabel);
        paneliLabeli.add(objekatLabel);
        paneliLabeli.add(autorLabel);
        desni.add(tabovi, BorderLayout.CENTER);
        desni.add(paneliLabeli, BorderLayout.SOUTH);
        desni.add(statePanel,BorderLayout.EAST);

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



        JTree projectExplorer = draftTree.generateTree(ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer());
        projectExplorer.setToggleClickCount(9999); //FIX: dupli klik da ga otvori on uzme pa ga zatvori

        JScrollPane scroll = new JScrollPane(projectExplorer);
        scroll.setMinimumSize(new Dimension(200, 150));
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, desni);
        getContentPane().add(split, BorderLayout.CENTER);
        split.setDividerLocation(250);
        split.setResizeWeight(0.2);

        projectView = new ProjectView(projectLabel, objekatLabel, autorLabel);
        roomView = new RoomView(tabovi);

        ProjectExplorer projectExplorerModel = ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer();
        projectExplorerModel.addSubscriber(projectView);
        projectExplorerModel.addSubscriber(roomView);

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
                        ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Dodavanje tabova " + selected.getDraftNode().getName());

                        if (projectExplorer.isExpanded(path)) {
                            collapseChildren(projectExplorer, path);
                        } else {
                            expandAllNodes(projectExplorer, path);
                        }
                    }
                    if (e.getClickCount() == 1) {
                        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
                        OsvezavanjeLabela(selected);
                    }
                    lastClickTime = clickTime;
                }
            }
        });

        disableUndoAction();
        disableRedoAction();
    }

    public void enableUndoAction() {
        MainFrame.getInstance().getActionManager().getUndoAction().setEnabled(true);
        System.out.println("Undo ENABLED");

    }
    public void disableUndoAction() {
        MainFrame.getInstance().getActionManager().getUndoAction().setEnabled(false);
        System.out.println("Undo DISABLED");
    }
    public void enableRedoAction() {
        MainFrame.getInstance().getActionManager().getRedoAction().setEnabled(true);
        System.out.println("Redo ENABLED");
    }
    public void disableRedoAction() {
        MainFrame.getInstance().getActionManager().getRedoAction().setEnabled(false);
        System.out.println("Redo Disabled");
    }



    public void OsvezavanjeLabela(DraftTreeItem selected) {
        if(selected !=null) {
            ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Update on: " + selected.getDraftNode().getName());
        }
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
    private static void collapseChildren(JTree tree, TreePath path) {
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) path.getLastPathComponent();
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            DefaultMutableTreeNode childNode = (DefaultMutableTreeNode) node.getChildAt(i);
            TreePath childPath = path.pathByAddingChild(childNode);
            tree.collapsePath(childPath);
        }
        tree.collapsePath(path);
    }
    @Override
    public void updateSubscriber(String subscriberMessage) {
        if (subscriberMessage.contains("ERROR")) {
            JOptionPane.showMessageDialog(null, subscriberMessage, "Error", JOptionPane.ERROR_MESSAGE);
        } else if (subscriberMessage.contains("WARNING")) {
            JOptionPane.showMessageDialog(null, subscriberMessage, "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, subscriberMessage, "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
