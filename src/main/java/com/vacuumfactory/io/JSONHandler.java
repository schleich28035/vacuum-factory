package com.vacuumfactory.io;

import com.vacuumfactory.model.VacuumCleaner;
import com.vacuumfactory.storage.AbstractStorage;
import com.google.gson.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Класс для работы с JSON файлами (используя Gson)
 */
public class JSONHandler {
    private Gson gson;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");

    public JSONHandler() {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .setDateFormat("dd.MM.yyyy")
                .create();
    }

    /**
     * Чтение из JSON файла
     */
    public void readFromJSON(String filename, AbstractStorage storage) {
        try (FileReader reader = new FileReader(filename)) {
            JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray vacuumsArray = jsonObject.getAsJsonArray("vacuums");

            for (JsonElement element : vacuumsArray) {
                try {
                    VacuumCleaner vacuum = parseJsonElement(element.getAsJsonObject());
                    if (vacuum.validate()) {
                        storage.add(vacuum);
                    }
                } catch (Exception e) {
                    System.err.println("Ошибка парсинга элемента JSON: " + e.getMessage());
                }
            }

            System.out.println("Загружено из JSON: " + storage.size() + " записей");
        } catch (IOException e) {
            System.err.println("Ошибка чтения JSON: " + e.getMessage());
        }
    }

    /**
     * Парсинг JSON элемента в объект
     */
    private VacuumCleaner parseJsonElement(JsonObject obj) throws Exception {
        VacuumCleaner vacuum = new VacuumCleaner();

        vacuum.setId(obj.get("id").getAsInt());
        vacuum.setType(obj.get("type").getAsString());
        vacuum.setModel(obj.get("model").getAsString());
        vacuum.setPowerWatts(obj.get("powerWatts").getAsInt());
        vacuum.setDustCapacityLiters(obj.get("dustCapacityLiters").getAsDouble());
        vacuum.setFilterType(obj.get("filterType").getAsString());
        vacuum.setRobotic(obj.get("isRobotic").getAsBoolean());
        vacuum.setWeight(obj.get("weight").getAsDouble());

        String dateStr = obj.get("manufactureDate").getAsString();
        if (!dateStr.isEmpty()) {
            vacuum.setManufactureDate(dateFormat.parse(dateStr));
        }

        vacuum.setPrice(obj.get("price").getAsDouble());

        return vacuum;
    }

    /**
     * Запись в JSON файл
     */
    public void writeToJSON(String filename, AbstractStorage storage) {
        try (FileWriter writer = new FileWriter(filename)) {
            JsonObject root = new JsonObject();
            JsonArray vacuumsArray = new JsonArray();

            for (VacuumCleaner vacuum : storage.getAll()) {
                JsonObject vacuumObj = createJsonObject(vacuum);
                vacuumsArray.add(vacuumObj);
            }

            root.add("vacuums", vacuumsArray);

            gson.toJson(root, writer);
            System.out.println("Сохранено в JSON: " + storage.size() + " записей");
        } catch (IOException e) {
            System.err.println("Ошибка записи JSON: " + e.getMessage());
        }
    }

    /**
     * Создание JSON объекта из пылесоса
     */
    private JsonObject createJsonObject(VacuumCleaner vacuum) {
        JsonObject obj = new JsonObject();

        obj.addProperty("id", vacuum.getId());
        obj.addProperty("type", vacuum.getType());
        obj.addProperty("model", vacuum.getModel());
        obj.addProperty("powerWatts", vacuum.getPowerWatts());
        obj.addProperty("dustCapacityLiters", vacuum.getDustCapacityLiters());
        obj.addProperty("filterType", vacuum.getFilterType());
        obj.addProperty("isRobotic", vacuum.isRobotic());
        obj.addProperty("weight", vacuum.getWeight());

        if (vacuum.getManufactureDate() != null) {
            obj.addProperty("manufactureDate", dateFormat.format(vacuum.getManufactureDate()));
        } else {
            obj.addProperty("manufactureDate", "");
        }

        obj.addProperty("price", vacuum.getPrice());

        return obj;
    }
}
