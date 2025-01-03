package raf.draft.dsw.model.serialization;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"parent", "rectangle"})
public abstract class RoomElementMixIn {
}

