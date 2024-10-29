package raf.draft.dsw.core;

import raf.draft.dsw.controller.messagegenerator.ConsoleLogger;
import raf.draft.dsw.controller.messagegenerator.FileLogger;
import raf.draft.dsw.controller.messagegenerator.LoggerFactory;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.repository.DraftRoomExplorerImplementation;
import raf.draft.dsw.model.repository.DraftRoomRepository;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.structures.ProjectExplorer;

@Getter
@Setter
public class ApplicationFramework {
    //buduca polja za model celog projekta

    protected DraftRoomRepository draftRoomRepository;
    private static ApplicationFramework ApplicationFrameworkInstance = null;
    protected LoggerFactory loggerFactory;
    protected MessageGenerator messageGenerator;

    public static ApplicationFramework getInstance(){
        if(ApplicationFrameworkInstance == null){
            ApplicationFrameworkInstance = new ApplicationFramework();
        }
        return ApplicationFrameworkInstance;
    }

    private ApplicationFramework(){
        initialize();
    }


    public void initialize(){
        MainFrame mainFrame = MainFrame.getInstance();
        this.draftRoomRepository = new DraftRoomExplorerImplementation();

        this.loggerFactory = new LoggerFactory();
        this.messageGenerator = new MessageGenerator(loggerFactory);

        mainFrame.setVisible(true);
    }
}
