package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ActionManager {
    private ExitAction exitAction = new ExitAction();
    private AboutUsAction aboutUsAction = new AboutUsAction();
    private NewProjectAction newProjectAction = new NewProjectAction();
    private RemoveProjectAction newProjectRemoveAction = new RemoveProjectAction();
    private NewBuildingAction newBuildingAction = new NewBuildingAction();
    private NewRoomAction newRoomAction = new NewRoomAction();
    private AutorAction autorAction = new AutorAction();
    private RenameAction renameAction = new RenameAction();
    private ProjectPathAction projectPathAction = new ProjectPathAction();
    private NewRoomElementAction newRoomElementAction = new NewRoomElementAction();
}
