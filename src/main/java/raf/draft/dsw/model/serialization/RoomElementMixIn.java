package raf.draft.dsw.model.serialization;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"parent", "rectangle","selectedTab","startLocation", "endLocation"})
public abstract class RoomElementMixIn {
}

