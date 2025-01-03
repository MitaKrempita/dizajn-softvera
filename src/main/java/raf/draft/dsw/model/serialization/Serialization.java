package raf.draft.dsw.model.serialization;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.gui.swing.tree.RoomView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.RoomElement;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Serialization {

    ObjectMapper objectMapper = new ObjectMapper();

    public Serialization() {
        objectMapper.addMixIn(Room.class, RoomMixIn.class);
        objectMapper.addMixIn(RoomElement.class, RoomElementMixIn.class);
    }

    public void serealizuj(Room room) {
        try {
            JsonNode jsonNode = objectMapper.valueToTree(room);

            System.out.println(jsonNode.toString());

            try (FileWriter writer = new FileWriter(room.getFilePath() + "\\" + room.getName() + ".json")) {
                objectMapper.writerWithDefaultPrettyPrinter().writeValue(writer, jsonNode);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Room deserealizuj(File file) throws IOException {
        return objectMapper.readValue(file, Room.class);
    }

    public void updateRoom(Room existingRoom, Room newRoom) {
        RoomView selectedTab = (RoomView) MainFrame.getInstance().getTabovi().getSelectedComponent();
        existingRoom.setLocation(newRoom.getLocation());
        existingRoom.setDimension(newRoom.getDimension());
        existingRoom.setChanged(newRoom.isChanged());
        existingRoom.setFilePath(newRoom.getFilePath());
        System.out.println("Mjau:" + newRoom.getDimension());
        selectedTab.setDimension(newRoom.getDimension());
        for (int i = 0; newRoom.getFurniture().size() > i; i++) {
            if (!existingRoom.furniture.contains(newRoom.getFurniture().get(i))) {
                RoomElement element = newRoom.getFurniture().get(i);

            }

            for (RoomElement furniture : existingRoom.getFurniture()) {
                furniture.refreshRectangle();
            }
        }


    }
}

