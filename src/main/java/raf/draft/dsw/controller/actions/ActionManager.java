package raf.draft.dsw.controller.actions;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.controller.stateactions.*;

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
    private SaveAction saveAction = new SaveAction();
    private SaveAsAction saveAsAction = new SaveAsAction();
    private OpenAction openAction = new OpenAction();
    private OrganizeAction organizeAction = new OrganizeAction();

    /** States */
    private AddAction addAction = new AddAction();
    private CopyAction copyAction = new CopyAction();
    private DeleteAction deleteAction = new DeleteAction();
    private EditElementAction editElementAction = new EditElementAction();
    private MoveAction moveAction = new MoveAction();
    private PasteAction pasteAction = new PasteAction();
    private ResizeAction resizeAction = new ResizeAction();
    private RotateRightAction rotateRightAction = new RotateRightAction();
    private RotateLeftAction rotateLeftAction = new RotateLeftAction();
    private SelectAction selectAction = new SelectAction();

    /** Commands */
    private UndoAction undoAction = new UndoAction();
    private RedoAction redoAction = new RedoAction();

}
