package fr.greta.tasks;

import fr.greta.controllers.SendEmailController;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import sendinblue.ApiException;

import java.io.File;
import java.io.IOException;

/**
 * Represents a background task for sending an email with an attachment.
 * <p>
 * This class extends {@link Thread} and executes email sending asynchronously.
 * </p>
 */
public class SendEmailTask extends Thread {

    /**
     * Email address of the recipient.
     */
    private final String receiverEmail;

    /**
     * Name of the recipient, used for personalization.
     */
    private final String receiverName;

    /**
     * File to attach to the email.
     */
    private final File file;

    private final Formulaire form;

    /**
     * Constructs a new SendEmailTask.
     *
     * @param receiverEmail    the email address of the recipient
     * @param receiverNameFile the name of the recipient
     * @param file             the file to attach to the email
     */
    public SendEmailTask(String receiverEmail, String receiverNameFile, File file, Formulaire form) {
        this.receiverEmail = receiverEmail;
        this.receiverName = receiverNameFile;
        this.file = file;
        this.form = form;
    }

    /**
     * Executes the task to send the email.
     * <p>
     * Calls {@link SendEmailController#send(String, String, File)} internally.
     * If an {@link IOException} or {@link ApiException} occurs, it is wrapped in a {@link RuntimeException}.
     * </p>
     */
    @Override
    public void run() {
        try {
            Thread.sleep(10000);
            WriteFilesTask.writeTextFile textTasks = new WriteFilesTask.writeTextFile(form);
            WriteFilesTask.writeTextFile.writeOrders t = textTasks.new writeOrders();
            t.start();
            SendEmailController.send(receiverEmail, receiverName, file);
            ShowMessage.show("Email sent successfully", false, form);
        } catch (IOException | ApiException e) {
            ShowMessage.show(e.getMessage(), true, form);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
