package raf.draft.dsw.core;

import raf.draft.dsw.controller.messagegenerator.ConsoleLogger;
import raf.draft.dsw.controller.messagegenerator.FileLogger;
import raf.draft.dsw.controller.messagegenerator.LoggerFactory;
import raf.draft.dsw.controller.messagegenerator.MessageGenerator;
import raf.draft.dsw.gui.swing.MainFrame;
import raf.draft.dsw.model.messages.Message;
import raf.draft.dsw.model.repository.DraftRoomRepository;

public class ApplicationFramework {
    //buduca polja za model celog projekta

    protected DraftRoomRepository draftRoomRepository;
    private static ApplicationFramework ApplicationFrameworkInstance;

    private ApplicationFramework(){
        initialize();
    }
    public static ApplicationFramework getInstance(){
        if(ApplicationFrameworkInstance == null){
            ApplicationFrameworkInstance = new ApplicationFramework();
        }
        return ApplicationFrameworkInstance;
    }

    public void initialize(){
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);

        LoggerFactory loggerFactory = new LoggerFactory();
        MessageGenerator messageGenerator = new MessageGenerator(loggerFactory);


    }
}
