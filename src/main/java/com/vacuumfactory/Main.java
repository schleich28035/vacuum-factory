package com.vacuumfactory;

import com.vacuumfactory.storage.MapStorage;
import com.vacuumfactory.ui.MenuManager;


/**
 * Главный класс приложения
 * Согласно требованию 1: в main только создание объектов и вызов методов
 */
public class Main {

    public static void main(String[] args) {

        // Создание хранилища данных (используем MapStorage с автосортировкой)
        MapStorage storage = new MapStorage();
//выделяем память для объекта и готовый объект(после выполнение конструктора MapStorage()) кладем в переменную storage
        // Создание и запуск менеджера меню
        MenuManager menuManager = new MenuManager(storage);

        // Вызов главного меню
        menuManager.showMainMenu();
    }
}
