package com.vacuumfactory.test;
//Программа говорит компилятору:
//
//"Этот класс находится в пакете com.vacuumfactory.test".
//Пакет — это папка внутри проекта.
import com.vacuumfactory.model.VacuumCleaner;
import com.vacuumfactory.storage.ListStorage;
import com.vacuumfactory.storage.MapStorage;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

/**
 * UNIT тесты для VacuumCleaner и Storage
 */
public class VacuumCleanerTest {

    private VacuumCleaner vacuum;
    private ListStorage listStorage;
    private MapStorage mapStorage;
//В JUnit тестовый класс — обычный класс с методами, отмеченными аннотацией @Test.
    @BeforeEach//JUnit вызывает этот метод перед каждым тестом.

   // То есть каждый тест начинается с чистой среды.
    void setUp() {
        vacuum = new VacuumCleaner(1, "Робот", "RoboClean X5", new Date(),
                25000.0, 1800, 0.6, "HEPA", true, 3.5);
        listStorage = new ListStorage();
        mapStorage = new MapStorage();
    }
//конструктор нужен для того, чтобы:
//
//выделить память под объект,
//
//заполнить его поля начальными значениями,
//
//гарантировать, что объект создан в “готовом” состоянии,
//
//защитить объект от того, чтобы его использовали с пустыми полями.
//
//То есть конструктор — это как "сборщик" объекта.
//До вызова конструктора — объекта нет.
//После вызова — готовый экземпляр, у которого уже заполнены все поля.
    @Test
    @DisplayName("Тест создания пылесоса")
    void testVacuumCreation() {
        assertNotNull(vacuum);
        assertEquals(1, vacuum.getId());
        assertEquals("Робот", vacuum.getType());
        assertEquals("RoboClean X5", vacuum.getModel());
        assertTrue(vacuum.isRobotic());
    }

    @Test
    @DisplayName("Тест валидации корректных данных")
    void testValidData() {
        assertTrue(vacuum.validate());
    }

    @Test
    @DisplayName("Тест валидации некорректного ID")
    void testInvalidId() {
        vacuum.setId(-1);
        assertFalse(vacuum.validate());
    }

    @Test
    @DisplayName("Тест валидации некорректной мощности")
    void testInvalidPower() {
        vacuum.setPowerWatts(10000);
        assertFalse(vacuum.validate());
    }

    @Test
    @DisplayName("Тест валидации пустого типа")
    void testEmptyType() {
        vacuum.setType("");
        assertFalse(vacuum.validate());
    }

    @Test
    @DisplayName("Тест валидации отрицательной цены")
    void testNegativePrice() {
        vacuum.setPrice(-100);
        assertFalse(vacuum.validate());
    }

    @Test
    @DisplayName("Тест добавления в ListStorage")
    void testAddToListStorage() {
        listStorage.add(vacuum);
        assertEquals(1, listStorage.size());
        assertEquals(vacuum, listStorage.getById(1));
    }

    @Test
    @DisplayName("Тест добавления в MapStorage")
    void testAddToMapStorage() {
        mapStorage.add(vacuum);
        assertEquals(1, mapStorage.size());
        assertTrue(mapStorage.contains(1));
    }

    @Test
    @DisplayName("Тест обновления в хранилище")
    void testUpdateInStorage() {
        listStorage.add(vacuum);
        vacuum.setPrice(30000.0);
        listStorage.update(vacuum);

        VacuumCleaner updated = listStorage.getById(1);
        assertEquals(30000.0, updated.getPrice());
    }

    @Test
    @DisplayName("Тест удаления из хранилища")
    void testDeleteFromStorage() {
        listStorage.add(vacuum);
        assertEquals(1, listStorage.size());

        listStorage.delete(1);
        assertEquals(0, listStorage.size());
        assertNull(listStorage.getById(1));
    }

    @Test
    @DisplayName("Тест добавления нескольких пылесосов")
    void testMultipleVacuums() {
        VacuumCleaner v2 = new VacuumCleaner(2, "Вертикальный", "StandUp Pro",
                new Date(), 15000.0, 2200, 1.5, "Циклон", false, 5.0);
        VacuumCleaner v3 = new VacuumCleaner(3, "Промышленный", "Heavy Duty",
                new Date(), 45000.0, 3000, 5.0, "Мешок", false, 12.0);

        mapStorage.add(vacuum);
        mapStorage.add(v2);
        mapStorage.add(v3);

        assertEquals(3, mapStorage.size());
    }

    @Test
    @DisplayName("Тест сортировки в SortedMap")
    void testMapSorting() {
        VacuumCleaner v3 = new VacuumCleaner(3, "Type3", "Model3",
                new Date(), 15000.0, 2200, 1.5, "HEPA", false, 5.0);
        VacuumCleaner v1 = new VacuumCleaner(1, "Type1", "Model1",
                new Date(), 25000.0, 1800, 0.6, "Циклон", true, 3.5);
        VacuumCleaner v2 = new VacuumCleaner(2, "Type2", "Model2",
                new Date(), 30000.0, 2000, 1.0, "HEPA", false, 4.0);

        // Добавляем в произвольном порядке
        mapStorage.add(v3);
        mapStorage.add(v1);
        mapStorage.add(v2);

        // Проверяем, что ID отсортированы
        Object[] ids = mapStorage.getIds().toArray();
        assertEquals(1, ids[0]);
        assertEquals(2, ids[1]);
        assertEquals(3, ids[2]);
    }

    @Test
    @DisplayName("Тест невалидных данных не добавляются")
    void testInvalidDataNotAdded() {
        VacuumCleaner invalid = new VacuumCleaner(-1, "", "",
                new Date(), -100.0, -500, -1.0, "", false, -5.0);

        listStorage.add(invalid);
        assertEquals(0, listStorage.size());
    }

    @Test
    @DisplayName("Тест метода toString")
    void testToString() {
        String str = vacuum.toString();
        assertNotNull(str);
        assertTrue(str.contains("ID: 1"));
        assertTrue(str.contains("Робот"));
        assertTrue(str.contains("RoboClean X5"));
    }

    @Test
    @DisplayName("Тест геттеров и сеттеров")
    void testGettersSetters() {
        vacuum.setId(99);
        assertEquals(99, vacuum.getId());

        vacuum.setType("Новый тип");
        assertEquals("Новый тип", vacuum.getType());

        vacuum.setPowerWatts(2500);
        assertEquals(2500, vacuum.getPowerWatts());

        vacuum.setDustCapacityLiters(2.0);
        assertEquals(2.0, vacuum.getDustCapacityLiters());

        vacuum.setWeight(6.5);
        assertEquals(6.5, vacuum.getWeight());

        vacuum.setPrice(35000.0);
        assertEquals(35000.0, vacuum.getPrice());
    }

    @AfterEach
    void tearDown() {
        vacuum = null;
        listStorage.clear();
        mapStorage.clear();
    }
}
