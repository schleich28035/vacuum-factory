package com.vacuumfactory.util;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

/**
 * Утилита для шифрования/расшифрования файлов
 */
//JSON хранит данные в виде структур ключ–значение и является более компактным.
//XML хранит данные в виде тегов и больше подходит для структурированных документов.
public class EncryptionUtil {
    private static final String ALGORITHM = "AES";
    private static final String KEY_FILE = "secret.key";

    /**
     * Генерация секретного ключа
     */
    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(128);
        return keyGen.generateKey();
    }

    /**
     * Сохранение ключа в файл
     */
    public static void saveKey(SecretKey key, String filename) throws IOException {
        byte[] keyBytes = key.getEncoded();
        String encodedKey = Base64.getEncoder().encodeToString(keyBytes);
        Files.write(Paths.get(filename), encodedKey.getBytes());
    }

    /**
     * Загрузка ключа из файла
     */
    public static SecretKey loadKey(String filename) throws IOException {
        byte[] keyBytes = Files.readAllBytes(Paths.get(filename));
        String encodedKey = new String(keyBytes);
        byte[] decodedKey = Base64.getDecoder().decode(encodedKey);
        return new SecretKeySpec(decodedKey, 0, decodedKey.length, ALGORITHM);
    }

    /**
     * Шифрование файла
     */
    public static void encryptFile(String inputFile, String outputFile) throws Exception {
        SecretKey key;

        // Проверяем наличие ключа
        File keyFile = new File(KEY_FILE);
        if (keyFile.exists()) {
            key = loadKey(KEY_FILE);
        } else {
            key = generateKey();
            saveKey(key, KEY_FILE);
            System.out.println("Создан новый ключ шифрования: " + KEY_FILE);
        }

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, key);

        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            byte[] inputBytes = new byte[(int) new File(inputFile).length()];
            fis.read(inputBytes);

            byte[] outputBytes = cipher.doFinal(inputBytes);
            fos.write(outputBytes);
        }

        System.out.println("Файл зашифрован: " + outputFile);
    }

    /**
     * Расшифрование файла
     */
    public static void decryptFile(String inputFile, String outputFile) throws Exception {
        SecretKey key = loadKey(KEY_FILE);

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, key);

        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            byte[] inputBytes = new byte[(int) new File(inputFile).length()];
            fis.read(inputBytes);

            byte[] outputBytes = cipher.doFinal(inputBytes);
            fos.write(outputBytes);
        }

        System.out.println("Файл расшифрован: " + outputFile);
    }

    /**
     * Проверка наличия файла ключа
     */
    public static boolean keyExists() {
        return new File(KEY_FILE).exists();
    }
}
