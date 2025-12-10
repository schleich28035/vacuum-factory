package com.vacuumfactory.ui;

import com.vacuumfactory.io.*;
import com.vacuumfactory.model.VacuumCleaner;
import com.vacuumfactory.storage.AbstractStorage;
import com.vacuumfactory.util.*;

import java.text.SimpleDateFormat;
import java.util.*;

/*
 * Класс MenuManager — отвечает за всё взаимодействие
 * пользователя с программой через консольное меню.
 */
/* Класс для управления меню приложения
 */
public class MenuManager {
    // Хранилище (ListStorage, MapStorage или FileStorage)
    private AbstractStorage storage;
    private Scanner scanner;
    // Обработчики файлов разных форматов (TXT, XML, JSON)
    private TextFileHandler textFileHandler;
    private XMLHandler xmlHandler;
    private JSONHandler jsonHandler;
    private SimpleDateFormat dateFormat;
    /*
     * Конструктор MenuManager
     * Принимает объект хранилища (например, ListStorage)
     * и инициализирует все вспомогательные инструменты.
     */
    public MenuManager(AbstractStorage storage) {
        this.storage = storage;// ссылка на хранилище
        this.scanner = new Scanner(System.in);// работа с пользователем
        this.textFileHandler = new TextFileHandler();// работа с TXT файлами
        this.xmlHandler = new XMLHandler();// работа с XML файлами
        this.jsonHandler = new JSONHandler();
        this.dateFormat = new SimpleDateFormat("dd.MM.yyyy");
    }

    /* Главное меню
     *//*
     * Главное меню приложения.
     * Метод запускается из main() и работает,
     * пока пользователь не выберет "Выход".
     */
    public void showMainMenu() {
        boolean running = true;// флаг, определяющий работу меню

        while (running) {
            printMainMenu();
            // вывод вариантов действий
            int choice = readInt("Выберите действие: ");

            switch (choice) {
                case 1: addVacuum(); break;
                case 2: updateVacuum(); break;
                case 3: deleteVacuum(); break;
                case 4: viewAll(); break;
                case 5: findById(); break;
                case 6: sortingMenu(); break;
                case 7: fileMenu(); break;
                case 8: securityMenu(); break;
                case 9:
                    System.out.println("Выход из программы...");
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
        scanner.close();
    }

    /* Печать главного меню
     */
    private void printMainMenu() {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║  СИСТЕМА УПРАВЛЕНИЯ ФАБРИКОЙ ПЫЛЕСОСОВ ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("1. Добавить пылесос");
        System.out.println("2. Редактировать пылесос");
        System.out.println("3. Удалить пылесос");
        System.out.println("4. Показать все пылесосы");
        System.out.println("5. Найти по ID");
        System.out.println("6. Сортировка");
        System.out.println("7. Работа с файлами");
        System.out.println("8. Безопасность и архивация");
        System.out.println("9. Выход");
        System.out.println("─────────────────────────────────────────");
        System.out.println("Количество записей: " + storage.size());
    }

    /* Добавление нового пылесоса
     */
    private void addVacuum() {
        System.out.println("\n=== ДОБАВЛЕНИЕ ПЫЛЕСОСА ===");

        int id = readInt("ID: ");
        if (storage.contains(id)) {
            System.out.println("Пылесос с таким ID уже существует!");
            return;
        }

        String type = readString("Тип (например, Вертикальный, Робот): ");
        String model = readString("Модель: ");
        int power = readInt("Мощность (Вт): ");
        double capacity = readDouble("Объём пылесборника (л): ");
        String filter = readString("Тип фильтра (например, HEPA, Циклон): ");
        boolean isRobotic = readBoolean("Это робот-пылесос? (да/нет): ");
        double weight = readDouble("Вес (кг): ");
        Date date = readDate("Дата производства (дд.мм.гггг): ");
        double price = readDouble("Цена (руб.): ");

        VacuumCleaner vacuum = new VacuumCleaner(id, type, model, date, price,
                power, capacity, filter, isRobotic, weight);

        if (vacuum.validate()) {
            storage.add(vacuum);
            System.out.println("✓ Пылесос успешно добавлен!");
        } else {
            System.out.println("✗ Ошибка: данные не прошли валидацию!");
        }
    }
    /* Обновление данных пылесоса
     */
    private void updateVacuum() {
        System.out.println("\n=== РЕДАКТИРОВАНИЕ ПЫЛЕСОСА ===");
        int id = readInt("Введите ID пылесоса для редактирования: ");

        VacuumCleaner existing = storage.getById(id);
        if (existing == null) {
            System.out.println("Пылесос с ID " + id + " не найден!");
            return;
        }

        System.out.println("Текущие данные: " + existing);
        System.out.println("\nВведите новые данные (Enter для пропуска):");

        String type = readStringOptional("Тип [" + existing.getType() + "]: ", existing.getType());
        String model = readStringOptional("Модель [" + existing.getModel() + "]: ", existing.getModel());
        int power = readIntOptional("Мощность [" + existing.getPowerWatts() + "]: ", existing.getPowerWatts());
        double capacity = readDoubleOptional("Объём [" + existing.getDustCapacityLiters() + "]: ",
                existing.getDustCapacityLiters());
        String filter = readStringOptional("Фильтр [" + existing.getFilterType() + "]: ",
                existing.getFilterType());
        boolean isRobotic = existing.isRobotic();
        System.out.print("Робот [" + (existing.isRobotic() ? "Да" : "Нет") + "] (да/нет, Enter для пропуска): ");
        String robotStr = scanner.nextLine().trim();
        if (!robotStr.isEmpty()) {
            isRobotic = robotStr.equalsIgnoreCase("да") || robotStr.equalsIgnoreCase("yes");
        }

        double weight = readDoubleOptional("Вес [" + existing.getWeight() + "]: ", existing.getWeight());
        double price = readDoubleOptional("Цена [" + existing.getPrice() + "]: ", existing.getPrice());

        VacuumCleaner updated = new VacuumCleaner(id, type, model, existing.getManufactureDate(),
                price, power, capacity, filter, isRobotic, weight);

        if (updated.validate()) {
            storage.update(updated);
            System.out.println("✓ Пылесос успешно обновлён!");
        } else {
            System.out.println("✗ Ошибка: данные не прошли валидацию!");
        }
    }

    /* Удаление пылесоса
     */
    private void deleteVacuum() {
        System.out.println("\n=== УДАЛЕНИЕ ПЫЛЕСОСА ===");
        int id = readInt("Введите ID пылесоса для удаления: ");

        VacuumCleaner vacuum = storage.getById(id);
        if (vacuum == null) {
            System.out.println("Пылесос с ID " + id + " не найден!");
            return;
        }

        System.out.println("Найден: " + vacuum);
        if (readBoolean("Подтвердите удаление (да/нет): ")) {
            storage.delete(id);
            System.out.println("✓ Пылесос удалён!");
        } else {
            System.out.println("Удаление отменено.");
        }
    }

    /* Просмотр всех пылесосов с использованием итератора
     */
    /**
     * Метод выводит на экран все объекты из хранилища.
     *
     * storage.size() — проверка, есть ли элементы в хранилище.
     * storage.getAll().iterator() — получение итератора для обхода списка.
     * iterator.hasNext() — проверяет, есть ли следующий элемент.
     * iterator.next() — возвращает текущий элемент и сдвигает указатель вперёд.
     * count++ — вывод порядкового номера (увеличивается после вывода).
     *
     * vacuum — объект, у которого вызов toString() формирует строку для печати.
     */
    private void viewAll() {
        System.out.println("\n=== СПИСОК ВСЕХ ПЫЛЕСОСОВ ===");

        if (storage.size() == 0) {
            System.out.println("Список пуст.");
            return;
        }

        int count = 1;
        Iterator<VacuumCleaner> iterator = storage.getAll().iterator();
        while (iterator.hasNext()) {
            VacuumCleaner vacuum = iterator.next();
            System.out.println(count++ + ". " + vacuum);
        }
        System.out.println("\nВсего: " + storage.size() + " записей");
    }
    /**
     * Поиск объекта по ID.
     *
     * readInt(...) — запрашивает у пользователя число.
     * storage.getById(id) — возвращает объект или null, если ID не найден.
     *
     * vacuum != null — проверка, найден ли объект.
     * Вывод vacuum вызывает его метод toString().
     */
    /* Поиск по ID
     */
    private void findById() {
        int id = readInt("Введите ID для поиска: ");
        VacuumCleaner vacuum = storage.getById(id);

        if (vacuum != null) {
            System.out.println("\n✓ Найдено:");
            System.out.println(vacuum);
        } else {
            System.out.println("✗ Пылесос с ID " + id + " не найден.");
        }
    }
    /* Меню сортировки
     */
    private void sortingMenu() {
        SortingUtil.printSortingMenu();
        int choice = readInt("Выберите тип сортировки: ");

        if (choice == 0) return;

        List<VacuumCleaner> list = new ArrayList<>(storage.getAll());
        SortingUtil.applySorting(list, choice);

        System.out.println("\n✓ Отсортировано:");
        int count = 1;
        for (VacuumCleaner v : list) {
            System.out.println(count++ + ". " + v);
        }
    }

    /* Меню работы с файлами
     */
    private void fileMenu() {
        System.out.println("\n=== РАБОТА С ФАЙЛАМИ ===");
        System.out.println("1. Загрузить из TXT");
        System.out.println("2. Сохранить в TXT");
        System.out.println("3. Загрузить из XML");
        System.out.println("4. Сохранить в XML");
        System.out.println("5. Загрузить из JSON");
        System.out.println("6. Сохранить в JSON");
        System.out.println("0. Назад");

        int choice = readInt("Выберите действие: ");

        switch (choice) {
            case 1: textFileHandler.readFromFile("vacuums.txt", storage); break;
            case 2: textFileHandler.writeToFile("vacuums1.txt", storage); break;
            case 3: xmlHandler.readFromXML("vacuums.xml", storage); break;
            case 4: xmlHandler.writeToXML("vacuums.xml", storage); break;
            case 5: jsonHandler.readFromJSON("vacuums.json", storage); break;
            case 6: jsonHandler.writeToJSON("vacuums.json", storage); break;
        }
    }

    /**
     * Меню безопасности и архивации
     */
    private void securityMenu() {
        System.out.println("\n=== БЕЗОПАСНОСТЬ И АРХИВАЦИЯ ===");
        System.out.println("1. Зашифровать файл TXT");
        System.out.println("2. Расшифровать файл TXT");
        System.out.println("3. Создать ZIP архив");
        System.out.println("4. Распаковать ZIP архив");
        System.out.println("5. Создать JAR архив");
        System.out.println("0. Назад");

        int choice = readInt("Выберите действие: ");

        try {
            switch (choice) {
                case 1:
                    EncryptionUtil.encryptFile("vacuums.txt", "vacuums_encrypted.txt");
                    break;
                case 2:
                    EncryptionUtil.decryptFile("vacuums_encrypted.txt", "vacuums_decrypted.txt");
                    break;
                case 3:
                    ArchiveUtil.createZipArchive("vacuums.txt", "vacuums.zip");
                    break;
                case 4:
                    ArchiveUtil.extractZipArchive("vacuums.zip", "vacuums_extracted.txt");
                    break;
                case 5:
                    ArchiveUtil.createJarArchive("vacuums.txt", "vacuums.jar");
                    break;
            }
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // Вспомогательные методы для ввода
    private int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Некорректный ввод. " + prompt);
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private int readIntOptional(String prompt, int defaultValue) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) return defaultValue;
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Некорректный ввод. " + prompt);
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
    private double readDoubleOptional(String prompt, double defaultValue) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) return defaultValue;
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String readStringOptional(String prompt, String defaultValue) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }

    private boolean readBoolean(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("да") || input.equals("yes") || input.equals("y");
    }

    private Date readDate(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            return dateFormat.parse(input);
        } catch (Exception e) {
            System.out.println("Неверный формат даты, используется текущая дата.");
            return new Date();
        }
    }
}