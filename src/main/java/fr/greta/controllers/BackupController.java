package fr.greta.controllers;

import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import fr.greta.tasks.WriteFilesTask;

public class BackupController {

    /**
     * Creates a backup of all site data and writes it to a file.
     */
    public static void createBackup(Formulaire form) {
        try{
            WriteFilesTask.writeTextFile textTasks = new WriteFilesTask.writeTextFile(form);
            WriteFilesTask.writeTextFile.writeBackup t = textTasks.new writeBackup();
            t.start();
        }catch (Exception e){
            ShowMessage.show("Backup creation failed", true,form);
            LoggerController.error(e.getMessage());
        }

    }
}
