package fr.greta.tasks;

import fr.greta.controllers.LoggerController;
import fr.greta.controllers.SendFTPController;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;

public class SendFTPTask extends Thread {

    private Formulaire form;

    public SendFTPTask(Formulaire form) {
        this.form = form;
    }

    @Override
    public void run() {
        try {
            SendFTPController.send();
            ShowMessage.show("FTP sent successfully", false, form);
        } catch (Exception e) {
            ShowMessage.alert(e.getMessage(), true);
            LoggerController.error(e.getMessage());
        }
    }
}
