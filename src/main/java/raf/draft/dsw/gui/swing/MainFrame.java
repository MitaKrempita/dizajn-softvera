package raf.draft.dsw.gui.swing;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.ActionManager;
import raf.draft.dsw.controller.observer.ISubscriber;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.*;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;


@Getter
@Setter
public class MainFrame extends JFrame implements ISubscriber {

    public ActionManager actionManager;
    private static MainFrame instanceMainFrame = null;
    private DraftTree draftTree;
    private JTabbedPane tabbedPane;
    private JLabel projectLabel,  autorLabel, objekatLabel;
    private JTabbedPane tabovi = new JTabbedPane();
    private ProjectView projectView;
    private RoomView roomView;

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
        this.projectLabel = new JLabel("Putanja Projekta:");
        this.autorLabel = new JLabel("Autor:");
        this.objekatLabel = new JLabel("Objekat:");
    }

    private void initialize() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        JPanel paneliLabeli = new JPanel(new GridLayout(2, 2, 10, 0));

        JPanel desni = new JPanel(new BorderLayout());
        paneliLabeli.add(projectLabel);
        paneliLabeli.add(objekatLabel);
        paneliLabeli.add(autorLabel);
        desni.add(tabovi, BorderLayout.CENTER);
        desni.add(paneliLabeli, BorderLayout.SOUTH);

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
        projectExplorer.setToggleClickCount(99999999); // TODO FIX: dupli klik da ga otvori on uzme pa ga zatvori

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
                        OdaberiTabPoImenu(selected.getDraftNode().getName());

                                DodelaTabova(selected);
                                ObojiTabove();



                        if (projectExplorer.isExpanded(path)) {
                            collapseChildren(projectExplorer, path);
                        } else{
                            expandAllNodes(projectExplorer, path);
                        }

                    }
                    if (e.getClickCount() == 1) {
                        DraftTreeItem selected = (DraftTreeItem) MainFrame.getInstance().getDraftTree().getSelectedNode();
                        OsvezavanjeLabela(selected);
                        //TODO ako nista nije odabano izbaci ce Cannot invoke "raf.draft.dsw.gui.swing.tree.model.DraftTreeItem.getDraftNode()" because "selected" is null
                    }
                    lastClickTime = clickTime;
                }
            }


        });

    }
    public void OsvezavanjeLabela(DraftTreeItem selected)
    { if(selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING)
    {
        projectLabel.setText("Projekat :" + selected.getDraftNode().getParent().getName());
        objekatLabel.setText("Objekat : "+ selected.getDraftNode().getName());
    }
    else if(selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM)
    {

        if(selected.getDraftNode().getParent().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING)
        {
            objekatLabel.setText("Objekat : "+selected.getDraftNode().getParent().getName());
            projectLabel.setText("Projekat :"+selected.getDraftNode().getParent().getParent().getName());
        }
        else {
            projectLabel.setText("Projekat :"+selected.getDraftNode().getParent().getName());
            objekatLabel.setText("Objekat : /");
        }
    }
    else if(selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.PROJECT)
    {
        projectLabel.setText("Projekat :"+selected.getDraftNode().getName());
        objekatLabel.setText("Objekat : /");
        Project project = (Project) selected.getDraftNode();
        if(project.getAuthor() != null)
            autorLabel.setText("Autor: " + project.getAuthor());

    }
        if (selected.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.PROJECT_EXPLORER)
            autorLabel.setText("Autor: ");



        ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().notifySubscribers("Update on: " + selected.getDraftNode().getName());
    }
    private void DodelaTabova(DraftTreeItem selected) {
        for(int i =0; i< selected.getChildCount();i++)
        {
            DraftTreeItem dete = (DraftTreeItem) selected.getChildAt(i);
            if(dete.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING)
            {
            Color buildingColor = ((Building) dete.getDraftNode()).getColor();

                for (int j = 0; j < dete.getChildCount(); j++) {
                    DraftTreeItem unuce = (DraftTreeItem) dete.getChildAt(j);
                    String tabIme = unuce.getDraftNode().getName();
                    if (!daLiVecPostojiTab(tabIme)) {
                        CustomJPanel tab = new CustomJPanel((Building) dete.getDraftNode());
                        tabovi.addTab(tabIme, tab);
                        tabovi.setBackgroundAt(j, buildingColor);

                    }
                }
            }
            else if(dete.getDraftNode().getDraftNodeType() == DraftNode.DraftNodeType.ROOM) //sobe
            {
                if(!daLiVecPostojiTab(dete.getDraftNode().getName())) {
                    String tabIme = dete.getDraftNode().getName();
                    CustomJPanel tab = new CustomJPanel(null);
                    if(dete.getDraftNode().getParent().getDraftNodeType() == DraftNode.DraftNodeType.BUILDING) {
                        dete.getDraftNode().getParent();
                        tab = new CustomJPanel((Building) dete.getDraftNode().getParent());
                    }
                    tabovi.addTab(tabIme, tab);
                    ObojiTabove();
                }
            }

        }
    }
    private void OdaberiTabPoImenu(String ime) {
        for (int i = 0; i < tabovi.getTabCount(); i++) {
            if (tabovi.getTitleAt(i).equals(ime)) {
                tabovi.setSelectedIndex(i);
                return;
            }
        }
    }
    public void ObojiTabove()
    {
        for (int i = 0; i < tabovi.getTabCount(); i++)
        {

            Component component = tabovi.getComponentAt(i);
            CustomJPanel jp = (CustomJPanel) component;
            if(jp.otac !=null)
            //   paneli.get(i).setBackground(diksoneri.get(paneli.get(i)));
            tabovi.setBackgroundAt(i, jp.otac.getColor());
            else tabovi.setBackgroundAt(i,Color.white);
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

    @Override
    public void update(String subscriberMessage) {
        if(subscriberMessage.contains("ERROR")) {
            JOptionPane.showMessageDialog(null, subscriberMessage, "Error", JOptionPane.ERROR_MESSAGE);
        }
        else if(subscriberMessage.contains("WARNING")) {
            JOptionPane.showMessageDialog(null, subscriberMessage, "Warning", JOptionPane.WARNING_MESSAGE);
        }
        else {
            JOptionPane.showMessageDialog(null, subscriberMessage, "Info", JOptionPane.INFORMATION_MESSAGE);
        }

    }
}
