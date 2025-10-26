package fr.greta.helpers;

import fr.greta.ihm.Formulaire;

import javax.swing.*;
import java.awt.*;
import java.util.Queue;
import java.util.LinkedList;

public class ShowMessage {
    private static final Queue<Message> queue = new LinkedList<>();
    private static boolean isShowing = false;

    public static void show(String message, boolean isError, Formulaire form) {
        queue.add(new Message(message, isError, form));
        if (!isShowing) {
            showNext();
        }
    }

    private static void showNext() {
        Message msg = queue.poll();
        if (msg == null) {
            isShowing = false;
            return;
        }

        isShowing = true;
        String name = msg.isError ? "ERROR" : "SUCCESS";
        msg.form.setValue(name, msg.message);

        // Display message for 3 seconds, then show the next one
        new Timer(3000, e -> {
            msg.form.setValue(name, "");
            showNext();
        }) {{
            setRepeats(false);
            start();
        }};
    }

    /**
     * Displays a modal alert box (blocking dialog).
     *
     * @param message the message to show
     * @param isError true to show an error dialog, false for success/info
     */
    public static void alert(String message, boolean isError) {
        EventQueue.invokeLater(() -> {
            String title = isError ? "Error" : "Success";
            int messageType = isError ? JOptionPane.ERROR_MESSAGE : JOptionPane.INFORMATION_MESSAGE;

            JOptionPane.showMessageDialog(null, message, title, messageType);
        });
    }

    private static class Message {
        String message;
        boolean isError;
        Formulaire form;

        Message(String message, boolean isError, Formulaire form) {
            this.message = message;
            this.isError = isError;
            this.form = form;
        }
    }
}
