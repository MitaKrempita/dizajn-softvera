package raf.draft.dsw.gui.swing.painter;

import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.elements.Boiler;

import javax.swing.*;
import java.awt.*;

public class BoilerPainter extends Painter {
    private Boiler boiler;
    private JTabbedPane tabovi = MainFrame.getInstance().getTabovi();
    private RoomView selectedTab= (RoomView) tabovi.getSelectedComponent();
    private Room room;
    public BoilerPainter(Boiler boiler)
    {
        this.boiler = boiler;
        room = selectedTab.getRoom();
        if(!room.getFurniture().contains(boiler)) {
            room.getFurniture().add(boiler);
        }
        if(!room.getChildren().contains(boiler))
        {
            room.addChild(boiler);
        }
        selectedTab.getElementPainters().add(this);
    }
    @Override
    public void paint(Graphics2D g2D) {
        int x = Math.round(boiler.getLocation().x * selectedTab.getRazlikaX());
        int y =Math.round(boiler.getLocation().y* selectedTab.getRazlikaY());
        int width = Math.round(boiler.getDimension().width/ selectedTab.getRazlikaWid());
        int height = Math.round(boiler.getDimension().height/ selectedTab.getRazlikaHei());

        g2D.drawOval(x,y,width,height);

        int fontSize = (int) (Math.min(width, height) * 0.1f);
        g2D.setFont(new Font("Arial", Font.PLAIN, fontSize));

        g2D.drawString("X", x + width / 2 - fontSize / 2, y + height / 2 + fontSize / 4);
        if (selectedTab != null) {
            selectedTab.repaint();
        }
    }
}
