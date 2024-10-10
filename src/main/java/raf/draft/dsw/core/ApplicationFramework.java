package raf.draft.dsw.core;

import raf.draft.dsw.gui.swing.MainFrame;

public class ApplicationFramework {
    //buduca polja za model celog projekta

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
    }
}
