package fr.greta.controllers;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.SecureRandom;

/**
 * The {@code EncryptionController} class provides utility methods for handling
 * AES-based symmetric encryption and decryption of files.
 * <p>
 * It supports the following functionalities:
 * <ul>
 *     <li>Generating new AES secret keys.</li>
 *     <li>Encrypting files using AES in CBC mode with PKCS5 padding.</li>
 *     <li>Decrypting previously encrypted files (private method).</li>
 *     <li>Saving and loading AES keys from disk.</li>
 * </ul>
 * <p>
 * The encryption uses a randomly generated 16-byte Initialization Vector (IV),
 * which is prepended to the encrypted file to ensure decryption consistency.
 * <p>
 * <strong>Note:</strong> AES keys and IVs must be managed securely. This example
 * does not implement key rotation, secure key storage, or integrity checks.
 */
public class EncryptionController {

    /**
     * Generates a new AES symmetric key for encryption and decryption.
     * <p>
     * The method uses the {@link KeyGenerator} class to produce a random key
     * with a specified key size (128 bits by default).
     *
     * @return a newly generated {@link SecretKey} instance for AES encryption
     * @throws Exception if the AES algorithm is not available in the environment
     */
    public static SecretKey generateAESKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128); // Can also use 192 or 256 if supported
        return keyGen.generateKey();
    }

    /**
     * Encrypts a given file using the AES encryption algorithm (CBC mode with PKCS5 padding).
     * <p>
     * The method generates a random Initialization Vector (IV) for each encryption operation.
     * The IV is written at the start of the output file to allow correct decryption later.
     * <p>
     * The resulting encrypted file will have the same name as the input file
     * with the extension {@code .aes}.
     *
     * @param inputFile the {@link File} to be encrypted
     * @param key       the {@link SecretKey} used for AES encryption
     * @return the newly created encrypted {@link File}
     * @throws Exception if an error occurs during encryption or file I/O
     */
    public static File encryptFile(File inputFile, SecretKey key) throws Exception {
        File encryptedFile = new File(inputFile.getParent(), inputFile.getName() + ".aes");

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        cipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);

        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(encryptedFile)) {

            // Write IV at the start of the encrypted file
            fos.write(iv);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fos.write(output);
            }

            byte[] finalBytes = cipher.doFinal();
            if (finalBytes != null) fos.write(finalBytes);
        }

        return encryptedFile;
    }

    /**
     * Decrypts an AES-encrypted file using the provided secret key.
     * <p>
     * The method reads the Initialization Vector (IV) from the beginning of
     * the encrypted file and uses it to correctly initialize the cipher
     * for decryption.
     * <p>
     * <strong>Note:</strong> This method is {@code private} and intended
     * for internal use only.
     *
     * @param inputFile  the {@link File} containing encrypted data
     * @param outputFile the {@link File} to store the decrypted output
     * @param key        the {@link SecretKey} used for AES decryption
     * @throws Exception if an error occurs during decryption or file I/O
     */
    private static void decryptFile(File inputFile, File outputFile, SecretKey key) throws Exception {
        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            byte[] iv = new byte[16];
            fis.read(iv); // Read IV from beginning of file
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fos.write(output);
            }

            byte[] finalBytes = cipher.doFinal();
            if (finalBytes != null) fos.write(finalBytes);
        }
    }

    /**
     * Saves an AES {@link SecretKey} to a specified file path.
     * <p>
     * The key is stored in its encoded byte form (raw binary data).
     * <p>
     * <strong>Warning:</strong> Storing keys in plain files is insecure.
     * Consider using a secure key management service or encryption mechanism.
     *
     * @param key  the {@link SecretKey} to save
     * @param path the destination file path for the saved key
     * @throws IOException if an error occurs during file writing
     */
    public static void saveKey(SecretKey key, String path) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(path)) {
            fos.write(key.getEncoded());
        }
    }

    /**
     * Loads an AES {@link SecretKey} from a predefined file path.
     * <p>
     * This method expects the key file to be located at {@code config\secret.txt}.
     * The key file must contain the raw byte-encoded form of the AES key.
     *
     * @return the {@link SecretKey} reconstructed from the stored key file
     * @throws IOException if an error occurs while reading the key file
     */
    public static SecretKey loadKey() throws IOException {
        byte[] bytes = java.nio.file.Files.readAllBytes(new File("config\\secret.txt").toPath());
        return new SecretKeySpec(bytes, "AES");
    }
}
