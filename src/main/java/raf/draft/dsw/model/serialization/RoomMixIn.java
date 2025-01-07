package raf.draft.dsw.model.serialization;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"parent","children","rectangle", "changed"})
public abstract class RoomMixIn {

}
