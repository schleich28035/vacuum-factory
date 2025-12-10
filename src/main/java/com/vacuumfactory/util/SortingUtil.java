package com.vacuumfactory.util;

import com.vacuumfactory.model.VacuumCleaner;
import java.util.*;

/**
 * Утилита для сортировки с использованием Comparator и лямбда-выражений
 */

public class SortingUtil {

    /**
     * Сортировка по ID
     */
    public static void sortById(List<VacuumCleaner> list) {
        Collections.sort(list, (v1, v2) -> Integer.compare(v1.getId(), v2.getId()));
    }

    /**
     * Сортировка по цене (возрастание)
     */
    public static void sortByPrice(List<VacuumCleaner> list) {
        Collections.sort(list, Comparator.comparingDouble(VacuumCleaner::getPrice));
    }

    /**
     * Сортировка по цене (убывание)
     */
    public static void sortByPriceDesc(List<VacuumCleaner> list) {
        Collections.sort(list, (v1, v2) -> Double.compare(v2.getPrice(), v1.getPrice()));
    }

    /**
     * Сортировка по мощности
     */
    public static void sortByPower(List<VacuumCleaner> list) {
        list.sort(Comparator.comparingInt(VacuumCleaner::getPowerWatts).reversed());
    }

    /**
     * Сортировка по типу, затем по модели
     */
    public static void sortByTypeAndModel(List<VacuumCleaner> list) {
        list.sort(Comparator.comparing(VacuumCleaner::getType)
                .thenComparing(VacuumCleaner::getModel));
    }

    /**
     * Сортировка по дате производства
     */
    public static void sortByDate(List<VacuumCleaner> list) {
        list.sort((v1, v2) -> {
            if (v1.getManufactureDate() == null) return 1;
            if (v2.getManufactureDate() == null) return -1;
            return v1.getManufactureDate().compareTo(v2.getManufactureDate());
        });
    }

    /**
     * Сортировка по весу
     */
    public static void sortByWeight(List<VacuumCleaner> list) {
        list.sort(Comparator.comparingDouble(VacuumCleaner::getWeight));
    }

    /**
     * Сортировка по объёму пылесборника
     */
    public static void sortByDustCapacity(List<VacuumCleaner> list) {
        list.sort((v1, v2) -> Double.compare(v2.getDustCapacityLiters(), v1.getDustCapacityLiters()));
    }

    /**
     * Комплексная сортировка: роботы-пылесосы сначала, затем по цене
     */
    public static void sortRoboticFirst(List<VacuumCleaner> list) {
        list.sort(Comparator.comparing(VacuumCleaner::isRobotic).reversed()
                .thenComparingDouble(VacuumCleaner::getPrice));
    }

    /**
     * Печать меню сортировки
     */
    public static void printSortingMenu() {
        System.out.println("\n=== СОРТИРОВКА ===");
        System.out.println("1. По ID");
        System.out.println("2. По цене (возрастание)");
        System.out.println("3. По цене (убывание)");
        System.out.println("4. По мощности (убывание)");
        System.out.println("5. По типу и модели");
        System.out.println("6. По дате производства");
        System.out.println("7. По весу");
        System.out.println("8. По объёму пылесборника");
        System.out.println("9. Роботы сначала, затем по цене");
        System.out.println("0. Назад");
    }

    /**
     * Применение сортировки по выбору
     */
    public static void applySorting(List<VacuumCleaner> list, int choice) {
        switch (choice) {
            case 1: sortById(list); break;
            case 2: sortByPrice(list); break;
            case 3: sortByPriceDesc(list); break;
            case 4: sortByPower(list); break;
            case 5: sortByTypeAndModel(list); break;
            case 6: sortByDate(list); break;
            case 7: sortByWeight(list); break;
            case 8: sortByDustCapacity(list); break;
            case 9: sortRoboticFirst(list); break;
            default: System.out.println("Неверный выбор");
        }
    }
}
