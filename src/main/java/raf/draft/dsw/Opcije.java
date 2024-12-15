package raf.draft.dsw;

import raf.draft.dsw.model.structures.RoomElement;
import raf.draft.dsw.model.structures.elements.*;

public enum Opcije {

        Bathtub(Bathtub.class),
        Bed(Bed.class),
        Boiler(Boiler.class),
        Closet(Closet.class),
        Door(Door.class),
        Sink(Sink.class),
        Table(Table.class),
        Toilet(Toilet.class),
        WashingMachine(WashingMachine.class);
        private Class<? extends RoomElement> roomElementClass;

        Opcije(Class<? extends RoomElement> roomElementClass) {
                this.roomElementClass = roomElementClass;
        }

        public Class<? extends RoomElement> getRoomElementClass() {
                return roomElementClass;
        }

}
