package raf.draft.dsw.core;

import raf.draft.dsw.controller.messagegenerator.loggers.LoggerFactory;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.model.repository.DraftRoomExplorerImplementation;
import raf.draft.dsw.model.repository.DraftRoomRepository;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationFramework {
    //buduca polja za model celog projekta

    private DraftRoomRepository draftRoomRepository;
    private static ApplicationFramework ApplicationFrameworkInstance = null;
    private LoggerFactory loggerFactory;
    private MessageGenerator messageGenerator;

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
