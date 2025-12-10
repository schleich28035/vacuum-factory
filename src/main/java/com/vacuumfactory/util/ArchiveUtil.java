package com.vacuumfactory.util;

import java.io.*;
import java.util.zip.*;

/**
 * Утилита для архивации файлов
 */
public class ArchiveUtil {

    /**
     * Создание ZIP архива
     */
    public static void createZipArchive(String sourceFile, String zipFile) {
        try (FileOutputStream fos = new FileOutputStream(zipFile);
             ZipOutputStream zos = new ZipOutputStream(fos);
             FileInputStream fis = new FileInputStream(sourceFile)) {

            ZipEntry zipEntry = new ZipEntry(new File(sourceFile).getName());
            zos.putNextEntry(zipEntry);

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                zos.write(buffer, 0, length);
            }

            zos.closeEntry();
            System.out.println("Создан архив: " + zipFile);
        } catch (IOException e) {
            System.err.println("Ошибка создания архива: " + e.getMessage());
        }
    }

    /**
     * Распаковка ZIP архива
     */
    public static void extractZipArchive(String zipFile, String outputFile) {
        try (FileInputStream fis = new FileInputStream(zipFile);
             ZipInputStream zis = new ZipInputStream(fis)) {

            ZipEntry entry = zis.getNextEntry();
            if (entry != null) {
                try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = zis.read(buffer)) > 0) {
                        fos.write(buffer, 0, length);
                    }
                }
                System.out.println("Распакован файл: " + outputFile);
            }
            zis.closeEntry();
        } catch (IOException e) {
            System.err.println("Ошибка распаковки архива: " + e.getMessage());
        }
    }

    /**
     * Создание JAR архива (аналогично ZIP)
     */
    public static void createJarArchive(String sourceFile, String jarFile) {
        try (FileOutputStream fos = new FileOutputStream(jarFile);
             java.util.jar.JarOutputStream jos = new java.util.jar.JarOutputStream(fos);
             FileInputStream fis = new FileInputStream(sourceFile)) {

            java.util.jar.JarEntry jarEntry = new java.util.jar.JarEntry(new File(sourceFile).getName());
            jos.putNextEntry(jarEntry);

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                jos.write(buffer, 0, length);
            }

            jos.closeEntry();
            System.out.println("Создан JAR архив: " + jarFile);
        } catch (IOException e) {
            System.err.println("Ошибка создания JAR архива: " + e.getMessage());
        }
    }

    /**
     * Архивация нескольких файлов
     */
    public static void createZipWithMultipleFiles(String[] sourceFiles, String zipFile) {
        try (FileOutputStream fos = new FileOutputStream(zipFile);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            for (String sourceFile : sourceFiles) {
                File file = new File(sourceFile);
                if (!file.exists()) continue;

                try (FileInputStream fis = new FileInputStream(file)) {
                    ZipEntry zipEntry = new ZipEntry(file.getName());
                    zos.putNextEntry(zipEntry);

                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) > 0) {
                        zos.write(buffer, 0, length);
                    }
                    zos.closeEntry();
                }
            }
            System.out.println("Создан архив с файлами: " + zipFile);
        } catch (IOException e) {
            System.err.println("Ошибка создания архива: " + e.getMessage());
        }
    }
}
