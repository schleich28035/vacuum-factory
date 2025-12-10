package com.vacuumfactory.io;

import com.vacuumfactory.model.VacuumCleaner;
import com.vacuumfactory.storage.AbstractStorage;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/* Класс для работы с текстовыми файлами
 */
public class TextFileHandler {
    private static final Logger logger = Logger.getLogger(TextFileHandler.class.getName());
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");

    public TextFileHandler() {
        setupLogger();
    }

    private void setupLogger() {
        try {
            java.util.logging.FileHandler fh = new java.util.logging.FileHandler("errors.log", true);
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);
        } catch (IOException e) {
            System.err.println("Ошибка настройки логгера: " + e.getMessage());
        }
    }

    /* Чтение данных из текстового файла
     */
    public void readFromFile(String filename, AbstractStorage storage) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;

                try {
                    VacuumCleaner vacuum = parseLine(line);
                    if (vacuum.validate()) {
                        storage.add(vacuum);
                    } else {
                        logError(lineNumber, line, "Данные не прошли валидацию");
                    }
                } catch (Exception e) {
                    logError(lineNumber, line, e.getMessage());
                }
            }

            System.out.println("Загружено записей: " + storage.size());
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
            logger.severe("Ошибка чтения файла " + filename + ": " + e.getMessage());
        }
    }

    /* Парсинг строки в объект VacuumCleaner
     */
    private VacuumCleaner parseLine(String line) throws ParseException {
        String[] parts = line.split(";");
        if (parts.length < 10) {
            throw new IllegalArgumentException("Недостаточно полей в строке");
        }

        VacuumCleaner vacuum = new VacuumCleaner();

        // Парсинг с проверкой и очисткой данных
        vacuum.setId(parseIntSafe(parts[0]));
        vacuum.setType(cleanString(parts[1]));
        vacuum.setModel(cleanString(parts[2]));
        vacuum.setPowerWatts(parseIntSafe(parts[3]));
        vacuum.setDustCapacityLiters(parseDoubleSafe(parts[4]));
        vacuum.setFilterType(cleanString(parts[5]));
        vacuum.setRobotic(parseBooleanSafe(parts[6]));
        vacuum.setWeight(parseDoubleSafe(parts[7]));

        // Парсинг даты
        if (!parts[8].trim().isEmpty()) {
            vacuum.setManufactureDate(dateFormat.parse(parts[8].trim()));
        } else {
            vacuum.setManufactureDate(new Date());
        }

        vacuum.setPrice(parseDoubleSafe(parts[9]));

        return vacuum;
    }

    /* Безопасный парсинг целого числа
     */
    private int parseIntSafe(String value) {
        try {
            String cleaned = value.replaceAll("[^0-9-]", "");
            return cleaned.isEmpty() ? 0 : Integer.parseInt(cleaned);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    /* Безопасный парсинг дробного числа
     */
    private double parseDoubleSafe(String value) {
        try {
            String cleaned = value.replaceAll("[^0-9.,-]", "").replace(",", ".");
            return cleaned.isEmpty() ? 0.0 : Double.parseDouble(cleaned);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /* Безопасный парсинг boolean
     */
    private boolean parseBooleanSafe(String value) {
        String cleaned = value.trim().toLowerCase();
        return cleaned.equals("true") || cleaned.equals("да") || cleaned.equals("1");
    }

    /* Очистка строки от лишних символов
     */
    private String cleanString(String value) {
        return value != null ? value.trim() : "";
    }

    /* Логирование ошибок
     */
    private void logError(int lineNumber, String line, String message) {
        String errorMsg = String.format("Строка %d: %s | Данные: %s", lineNumber, message, line);
        System.err.println(errorMsg);
        logger.warning(errorMsg);
    }

    /**
     * Запись данных в текстовый файл
     */
    public void writeToFile(String filename, AbstractStorage storage) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (VacuumCleaner vacuum : storage.getAll()) {
                writer.println(vacuum.toFileString());
            }
            System.out.println("Сохранено записей: " + storage.size());
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + e.getMessage());
            logger.severe("Ошибка записи в файл " + filename + ": " + e.getMessage());
        }
    }
}