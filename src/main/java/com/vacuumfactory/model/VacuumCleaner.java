package com.vacuumfactory.model;

import java.text.SimpleDateFormat;
import java.util.Date;
//Мы подключаем два класса:
//
//SimpleDateFormat — для форматирования дат в строки.
//
//Date — тип данных даты.

/**
 * Класс для хранения данных о пылесосе
 */
public class VacuumCleaner extends AbstractProduct {
    private int powerWatts;
    private double dustCapacityLiters;
    private String filterType;
    private boolean isRobotic;
    private double weight;
//extends AbstractProduct — наследуемся от абстрактного класса.
//
//Что значит наследование здесь?
//
//VacuumCleaner:
//
//наследует поля: id, type, model, manufactureDate, price
//
//наследует поведение (геттеры/сеттеры)
//
//обязан переопределить абстрактные методы:
//
//getProductInfo()
//
//validate()
//
//toString()
    public VacuumCleaner() {
        super();
    }

    public VacuumCleaner(int id, String type, String model, Date manufactureDate,
                         double price, int powerWatts, double dustCapacityLiters,
                         String filterType, boolean isRobotic, double weight) {
        super(id, type, model, manufactureDate, price);
        this.powerWatts = powerWatts;
        this.dustCapacityLiters = dustCapacityLiters;
        this.filterType = filterType;
        this.isRobotic = isRobotic;
        this.weight = weight;
        //Эти строки присваивают значения полям VacuumCleaner.
    }

    @Override
    public String getProductInfo() {
        return String.format("Пылесос %s %s [ID: %d]", type, model, id);
        // String.format(...) — метод, который подставляет значения в строку по шаблону.
        // %s — placeholder (заменитель) строки (string)
        // %d — placeholder для целого числа (digit)
        // В итоге вместо %s подставится type и model, а вместо %d — id.
        //Что делает String.format?
        //
        //Берёт шаблон строки:
        //
        //"Пылесос %s %s [ID: %d]"
        //
        //
        //и подставляет:
        //
        //вместо первого %s → type
        //
        //вместо второго %s → model
        //
        //вместо %d → id
        //
        //Действие метода:
        //
        //"Сформируй красивую строку, содержащую модель пылесоса."
    }

    @Override
    public boolean validate() {
        if (id <= 0) return false;
        if (type == null || type.trim().isEmpty()) return false;
        if (model == null || model.trim().isEmpty()) return false;
        if (price < 0) return false;
        if (powerWatts < 0 || powerWatts > 5000) return false;
        if (dustCapacityLiters < 0 || dustCapacityLiters > 100) return false;
        if (weight < 0 || weight > 50) return false;
        return true;
        //validate()
        //@Override
        //public boolean validate() {
        //
        //
        //Метод проверяет корректность данных.
        //
        //Каждая строка — это логическая проверка:
    }

    // Геттеры и сеттеры
    public int getPowerWatts() {
        return powerWatts;
    }
// каждый метод делает только одно - возвращает значенеие поля/устанавливает значение, это простейшие операции доступа
    public void setPowerWatts(int powerWatts) {
        this.powerWatts = powerWatts;
    }

    public double getDustCapacityLiters() {
        return dustCapacityLiters;
    }

    public void setDustCapacityLiters(double dustCapacityLiters) {
        this.dustCapacityLiters = dustCapacityLiters;
    }

    public String getFilterType() {
        return filterType;
    }

    public void setFilterType(String filterType) {
        this.filterType = filterType;
    }

    public boolean isRobotic() {
        return isRobotic;
    }

    public void setRobotic(boolean robotic) {
        isRobotic = robotic;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        // SimpleDateFormat — класс, который преобразует дату в строку по заданному формату "dd.MM.yyyy".
        // String.format — формирует строку по шаблону, подставляя значения вместо %.
        // %d — целое число
        // %.2f — число с плавающей точкой (float/double) с 2 знаками после запятой
        // %s — строка
        // ?: — оператор выбора ("Да" если робот, "Нет" если нет)
        return String.format("ID: %d | Тип: %s | Модель: %s | Мощность: %dВт | " +
                        "Объём: %.2fл | Фильтр: %s | Робот: %s | Вес: %.2fкг | " +
                        "Дата: %s | Цена: %.2f руб.",
                id, type, model, powerWatts, dustCapacityLiters, filterType,
                isRobotic ? "Да" : "Нет", weight,
                manufactureDate != null ? sdf.format(manufactureDate) : "N/A", price);
    //шаблон (format) — скелет текста
        //
        //спецификаторы % — пустые ячейки
        //
        //значения в конце — тело, которое вставляется по порядку
    }

    // Метод для преобразования в строку для файла
    public String toFileString() {
        // Метод, который формирует строку для записи в файл (например, CSV)
// Значения разделяются точкой с запятой (;)
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        //sdf.format() превращает объект Date в строку вида 25.02.2024
        return String.format("%d;%s;%s;%d;%.2f;%s;%s;%.2f;%s;%.2f",
                id, type, model, powerWatts, dustCapacityLiters, filterType,
                isRobotic, weight,
                manufactureDate != null ? sdf.format(manufactureDate) : "", price);
    }
//И вот это делает твой метод toFileString():
//✔ 1. Берёт все поля пылесоса
//id, type, model, powerWatts, ...
//
//✔ 2. Превращает их в строку
//✔ 3. Между полями ставит точку с запятой ;
//✔ 4. Форматирует дату (иначе Date нельзя положить в текстовый файл)
//✔ 5. Возвращает готовую строку, которую можно сохранить в файл
}

