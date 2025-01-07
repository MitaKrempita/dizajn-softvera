package raf.draft.dsw.model.serialization;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"parent", "rectangle","isSelected", "selected","selectedTab","startLocation", "endLocation", "startDimension","endDimension"})
public abstract class RoomElementMixIn {
}

