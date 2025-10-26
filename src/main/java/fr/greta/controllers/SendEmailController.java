package fr.greta.controllers;

import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import fr.greta.tasks.SendEmailTask;
import io.github.cdimascio.dotenv.Dotenv;
import sendinblue.ApiClient;
import sendinblue.ApiException;
import sendinblue.Configuration;
import sendinblue.auth.ApiKeyAuth;
import sibApi.TransactionalEmailsApi;
import sibModel.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles sending transactional emails using the Sendinblue API.
 */
public class SendEmailController {

    private static final Dotenv dotenv = Dotenv.load();

    /**
     * Sends an email with an HTML body and attachment to a specified receiver.
     *
     * @param receiverEmail recipient's email address
     * @param receiverName  recipient's name
     * @param file          file to attach to the email
     * @throws IOException   if an I/O error occurs reading the attachment
     * @throws ApiException  if the Sendinblue API call fails
     */
    public static void send(String receiverEmail, String receiverName, File file) throws IOException, ApiException {
        String API_KEY = dotenv.get("MAIL_API_KEY", System.getenv("MAIL_API_KEY"));

        // Initialize Sendinblue client
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        ApiKeyAuth apiKey = (ApiKeyAuth) defaultClient.getAuthentication("api-key");
        apiKey.setApiKey(API_KEY);

        TransactionalEmailsApi api = new TransactionalEmailsApi();

        // Setup sender info
        SendSmtpEmailSender sender = new SendSmtpEmailSender();
        sender.setEmail("hajjoobidah@gmail.com");
        sender.setName("Obidah hajjo");

        // Setup recipient list
        List<SendSmtpEmailTo> toList = new ArrayList<>();
        SendSmtpEmailTo to = new SendSmtpEmailTo();
        to.setEmail(receiverEmail);
        to.setName(receiverName);
        toList.add(to);

        // Create email content
        SendSmtpEmail sendSmtpEmail = new SendSmtpEmail();
        sendSmtpEmail.setSender(sender);
        sendSmtpEmail.setTo(toList);
        sendSmtpEmail.setSubject("All delivered orders");

        String sb = "<html><body>" +
                "<h1>Dear " + receiverName + "</h1>" +
                "<p>I hope this message finds you well.</p>" +
                "<h3>Please find below the summary of all delivered orders</h3>" +
                "</body></html>";
        sendSmtpEmail.setHtmlContent(sb);

        // Attach file
        SendSmtpEmailAttachment attachment = new SendSmtpEmailAttachment();
        attachment.setName(file.getName());
        byte[] encode = Files.readAllBytes(Paths.get(file.getAbsolutePath()));
        attachment.setContent(encode);
        List<SendSmtpEmailAttachment> attachmentList = new ArrayList<>();
        attachmentList.add(attachment);
        sendSmtpEmail.setAttachment(attachmentList);

        // Send email
        api.sendTransacEmail(sendSmtpEmail);
    }

    /**
     * Sends an email containing the list of orders.
     * Writes the orders to a file before sending.
     */
    public static void sendEmail(Formulaire form) {
        try {
            SendEmailTask t2 = new SendEmailTask("almodaona@gmail.com", "obida hajjo", new File("text" + File.separator + "orders.txt"), form);
            t2.start();
        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
            LoggerController.error(e.getMessage());
        }
    }
}
