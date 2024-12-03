package raf.draft.dsw.controller.state;

import raf.draft.dsw.controller.state.concrete.*;

public class StateManager {

    // ProjectView je Mediator

    private State currentState;

    private AddState addState;
    private CopyState copyState;
    private PasteState pasteState;
    private DeleteState deleteState;
    private EditElementState editElementState;
    private EditRoomState editRoomState;
    private MoveState moveState;
    private ResizeState resizeState;
    private RotateState rotateState;
    private SelectState selectState;
    private ZoomState zoomState;

    public StateManager() {
        initStates();
    }

    private void initStates(){
        addState = new AddState();
        copyState = new CopyState();
        pasteState = new PasteState();
        deleteState = new DeleteState();
        editElementState = new EditElementState();
        editRoomState = new EditRoomState();
        moveState = new MoveState();
        resizeState = new ResizeState();
        rotateState = new RotateState();
        selectState = new SelectState();
        zoomState = new ZoomState();

        currentState = editRoomState;
    }

    public State getCurrentState(){
        return currentState;
    }

    public void setAddState(){
        currentState = addState;
    }

    public void setCopyState(){
        currentState = copyState;
    }
    public void setPasteState(){
        currentState = pasteState;
    }

    public void setDeleteState(){
        currentState = deleteState;
    }

    public void setEditElementState(){
        currentState = editElementState;
    }
    public void setEditRoomState(){
        currentState = editRoomState;
    }
    public void setMoveState(){
        currentState = moveState;
    }
    public void setResizeState(){
        currentState = resizeState;
    }

    public void setRotateState(){
        currentState = rotateState;
    }
    public void setSelectState(){
        currentState = selectState;
    }
    public void setZoomState(){
        currentState = zoomState;
    }
}
