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
    private SelectState selectState;
    private ZoomState zoomState;

    public StateManager() {
        initStates();
    }
    private void initStates(){
        this.addState = new AddState();
        this.copyState = new CopyState();
        this.pasteState = new PasteState();
        this.deleteState = new DeleteState();
        this.editElementState = new EditElementState();
        this.editRoomState = new EditRoomState();
        this.moveState = new MoveState();
        this.resizeState = new ResizeState();
        this.selectState = new SelectState();
        this.zoomState = new ZoomState();
        this.currentState = editRoomState;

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

    public void setSelectState(){
        currentState = selectState;
    }
    public void setZoomState(){
        currentState = zoomState;
    }

}
