package raf.draft.dsw.controller.actions;

import raf.draft.dsw.Opcije;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.messages.ErrorCode;
import raf.draft.dsw.model.messages.WarningCode;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class OrganizeAction extends AbstractRoomAction {

    public OrganizeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK | ActionEvent.SHIFT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/organize.png"));
        putValue(NAME, "Organize");
        putValue(SHORT_DESCRIPTION, "Organize my room");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        RoomView selected = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();
        if (selected == null || selected.getRoom() == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(WarningCode.ROOM_MUST_BE_SELECTED);
            return;
        }
        if(selected.getRoom().getDimension().width <=0 || selected.getRoom().getDimension().height <=0 || selected.getRoom().getDimension().equals(null))
        {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorCode.ROOM_SIZE_INVALID);
            return;
        }
        popup(selected);
    }

    JFrame mainFrame;
    private void popup(RoomView selected) {
        mainFrame = new JFrame("Organize Room");
        mainFrame.setSize(600, 400);
        mainFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        mainFrame.setLayout(null);
        mainFrame.setLocationRelativeTo(null);

        JTextField widthField = new JTextField();
        JTextField heightField = new JTextField();

        JComboBox<Opcije> comboBox = new JComboBox<>(Opcije.values());

        JPanel elementPanel = new JPanel();
        elementPanel.setLayout(new BoxLayout(elementPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(elementPanel);
        scrollPane.setBounds(10, 50, 560, 200);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        addComponentsToFrame(mainFrame, widthField, heightField, comboBox, scrollPane);

        JButton addButton = new JButton("Add");
        addButton.setBounds(400, 10, 80, 20);
        addButton.setEnabled(true);
        addButton.addActionListener(e -> addDugme(widthField, heightField, comboBox, elementPanel));

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(250, 270, 80, 30);
        submitButton.setEnabled(true);
        submitButton.addActionListener(e -> submitDugme(selected, elementPanel));

        mainFrame.add(addButton);
        mainFrame.add(submitButton);

        mainFrame.setVisible(true);
    }

    private void addDugme(JTextField widthField, JTextField heightField, JComboBox<Opcije> comboBox, JPanel elementPanel) {
        String widthText = widthField.getText();
        String heightText = heightField.getText();
        Opcije selectedOption = (Opcije) comboBox.getSelectedItem();

        try {
            int width = Integer.parseInt(widthText);
            int height = Integer.parseInt(heightText);

            JPanel itemPanel = new JPanel();
            itemPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

            JLabel elementLabel = new JLabel(selectedOption.name() + " (" + width + "x" + height + ")");
            elementLabel.putClientProperty("width", width);
            elementLabel.putClientProperty("height", height);
            elementLabel.putClientProperty("type", selectedOption);

            JButton removeButton = new JButton("X");
            removeButton.addActionListener(e -> {
                elementPanel.remove(itemPanel);
                elementPanel.revalidate();
                elementPanel.repaint();
            });

            itemPanel.add(elementLabel);
            itemPanel.add(removeButton);
            elementPanel.add(itemPanel);

            elementPanel.revalidate();
            elementPanel.repaint();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid width or height!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void submitDugme(RoomView selected, JPanel elementPanel) {
        Room room = selected.getRoom();
        List<RoomElement> furniture = new ArrayList<>(room.getFurniture());
        for (RoomElement roomElement : furniture) {
            room.removeChild(roomElement);
        }
        selected.getRoom().getFurniture().clear();
        selected.getElementPainters().clear();

        List<RoomElement> elements = new ArrayList<>();
        for (Component comp : elementPanel.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel itemPanel = (JPanel) comp;
                JLabel label = null;

                for (Component innerComp : itemPanel.getComponents()) {
                    if (innerComp instanceof JLabel) {
                        label = (JLabel) innerComp;
                    }
                }

                if (label != null) {
                    int width = (int) label.getClientProperty("width");
                    int height = (int) label.getClientProperty("height");
                    Opcije type = (Opcije) label.getClientProperty("type");

                    try {
                        RoomElement element = type.getRoomElementClass()
                                .getConstructor(String.class, DraftNode.class, Point.class, Dimension.class, double.class)
                                .newInstance(type.name(), selected.getRoom(), new Point(0, 0), new Dimension(width, height), 0);
                        elements.add(element);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        }

        Rectangle2D border = selected.getRootRect();
        int n = (int) Math.ceil(Math.sqrt(elements.size()));
        int cellWidth = (int) (border.getWidth() / n);
        int cellHeight = (int) (border.getHeight() / n);

        int index = 0;
        for (int i = 0; i < n && index < elements.size(); i++) {
            for (int j = 0; j < n && index < elements.size(); j++) {
                RoomElement element = elements.get(index++);
                int x = (int) (border.getX() + j * cellWidth);
                int y = (int) (border.getY() + i * cellHeight);
                element.setLocation(new Point(x, y));
                selected.getRoom().getFurniture().add(element);
            }
        }

        selected.repaint();
        mainFrame.hide();
    }


    private void addComponentsToFrame(JFrame frame, JTextField widthField, JTextField heightField, JComboBox<Opcije> comboBox, JScrollPane scrollPane) {
        JLabel widthLabel = new JLabel("Width:");
        widthLabel.setBounds(10, 10, 50, 20);
        widthField.setBounds(60, 10, 50, 20);

        JLabel heightLabel = new JLabel("Height:");
        heightLabel.setBounds(120, 10, 50, 20);
        heightField.setBounds(170, 10, 50, 20);

        JLabel comboBoxLabel = new JLabel("Elements:");
        comboBoxLabel.setBounds(230, 10, 60, 20);
        comboBox.setBounds(290, 10, 100, 20);

        frame.add(widthLabel);
        frame.add(widthField);
        frame.add(heightLabel);
        frame.add(heightField);
        frame.add(comboBoxLabel);
        frame.add(comboBox);
        frame.add(scrollPane);
    }
}
