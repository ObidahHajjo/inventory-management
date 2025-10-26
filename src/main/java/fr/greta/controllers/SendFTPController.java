package fr.greta.controllers;

import java.io.*;

import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import fr.greta.tasks.SendFTPTask;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

import javax.crypto.SecretKey;


public class SendFTPController {

    public static void send() throws Exception {
        String server = "109.234.166.12";
        int port = 21;
        String user = "ohajjo@obidah.hajjo.greta-bretagne-sud.org";
        String pass = "#Needfor123.";

        FTPClient ftpClient = new FTPClient();

        SecretKey key = EncryptionController.generateAESKey();

        String[] paths = new String[]{
                "data\\orders.dat",
                "data\\products.dat"
        };

        String remoteDir = "/java/backup";
        try {
            ftpClient.connect(server, port);
            ftpClient.login(user, pass);
            ftpClient.enterLocalPassiveMode();
            ftpClient.setFileType(FTP.BINARY_FILE_TYPE);

            ensureRemoteDirectoryExists(ftpClient, remoteDir);


            for (String path : paths) {
                File inputFile = new File(path);
                File encryptedFile = EncryptionController.encryptFile(inputFile, key);

                String fileName = encryptedFile.getName();
                String remoteFilePath = remoteDir + "/" + fileName;

                try (InputStream inputStream = new FileInputStream(encryptedFile)) {
                    if (!ftpClient.storeFile(remoteFilePath, inputStream)) {
                        throw new IOException("Failed to upload " + remoteFilePath + ftpClient.getReplyString());
                    }
                }
                encryptedFile.delete();
            }

            String keyPath = "data/aes.key";
            String remoteKeyPath = remoteDir + "/" + keyPath.split("/")[1];
            EncryptionController.saveKey(key, keyPath);
            try (InputStream inputStream = new FileInputStream(keyPath)) {
                if (!ftpClient.storeFile(remoteKeyPath, inputStream)) {
                    throw new IOException("Failed to upload " + remoteKeyPath + ftpClient.getReplyString());
                }
            }
            ftpClient.logout();
        } finally {
            if (ftpClient.isConnected()) {
                ftpClient.disconnect();
            }
        }
    }

    private static void ensureRemoteDirectoryExists(FTPClient ftpClient, String dirPath) throws IOException {
        String[] dirs = dirPath.split("/");
        String currentPath = "";
        for (String dir : dirs) {
            if (dir.isEmpty()) continue;
            currentPath += "/" + dir;
            if (!ftpClient.changeWorkingDirectory(currentPath)) {
                if (!ftpClient.makeDirectory(currentPath)) {
                    throw new IOException("Failed to create remote directory: " + currentPath);
                }
            }
        }
        ftpClient.changeWorkingDirectory(dirPath);
    }


    public static void sendFTP(Formulaire form) {
        SendFTPTask t = new SendFTPTask(form);
        try {
            t.start();
        } catch (Exception e) {
            ShowMessage.alert(e.getMessage(), true);
        }

    }
}
