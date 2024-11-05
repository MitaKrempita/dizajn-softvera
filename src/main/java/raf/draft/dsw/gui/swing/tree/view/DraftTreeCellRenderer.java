package raf.draft.dsw.gui.swing.tree.view;

import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.*;

import lombok.NoArgsConstructor;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;
import java.net.URL;

@NoArgsConstructor
public class DraftTreeCellRenderer extends DefaultTreeCellRenderer {

        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus) {

            super.getTreeCellRendererComponent(tree, value, sel,expanded, leaf, row, hasFocus);
            URL imageURL = null;


            if (((DraftTreeItem)value).getDraftNode() instanceof ProjectExplorer) {
                imageURL = getClass().getResource("/images/tree_diagram.png");
            }
            else if (((DraftTreeItem)value).getDraftNode() instanceof Project) {
                imageURL = getClass().getResource("/images/tree_project.png");
            }
            else if (((DraftTreeItem)value).getDraftNode() instanceof Building) {
                imageURL = getClass().getResource("/images/tree_building.png");
            }
            else if (((DraftTreeItem)value).getDraftNode() instanceof Room) {
               imageURL = getClass().getResource("/images/tree_room.png");
            }

            Icon icon = null;
            if (imageURL != null) {
                ImageIcon originalIcon = new ImageIcon(imageURL);
                // Resize the image to a desired width and height (e.g., 16x16)
                Image originalImage = originalIcon.getImage();
                Image resizedImage = originalImage.getScaledInstance(16, 16, Image.SCALE_SMOOTH);
                icon = new ImageIcon(resizedImage);
            }
            setIcon(icon);
            return this;
        }

}


