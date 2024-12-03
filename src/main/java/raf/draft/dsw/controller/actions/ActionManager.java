package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.actions.stateactions.*;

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

    /** States*/
    private AddAction addAction = new AddAction();
    private CopyAction copyAction = new CopyAction();
    private DeleteAction deleteAction = new DeleteAction();
    private EditElementAction editElementAction = new EditElementAction();
    private EditRoomAction editRoomAction = new EditRoomAction();
    private MoveAction moveAction = new MoveAction();
    private PasteAction pasteAction = new PasteAction();
    private ResizeAction resizeAction = new ResizeAction();
    private RotateAction rotateAction = new RotateAction();
    private SelectAction selectAction = new SelectAction();
    private ZoomAction zoomAction = new ZoomAction();
}
