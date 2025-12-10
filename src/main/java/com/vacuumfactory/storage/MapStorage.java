package com.vacuumfactory.storage;

import com.vacuumfactory.model.VacuumCleaner;
import java.util.*;

/**
 * Хранилище на основе Map (TreeMap для автоматической сортировки по ID)
 */
/**
 * Хранилище на основе Map.
 *
 * Используется TreeMap:
 *  - ключ:     Integer  (ID пылесоса)
 *  - значение: VacuumCleaner
 *
 * TreeMap автоматически сортирует элементы по ключам (ID)
 * → поэтому объекты всегда идут в порядке их идентификаторов.
 */
public class MapStorage extends AbstractStorage {
    // Хранилище пылесосов:
    // SortedMap гарантирует сортировку,
    // а TreeMap — конкретная реализация сортированного словаря.
    private SortedMap<Integer, VacuumCleaner> vacuums;
    /**
     * Конструктор.
     * Создаём пустой TreeMap — отсортированное хранилище.
     */
    public MapStorage() {
        this.vacuums = new TreeMap<>();
    }
    /**
     * Добавление нового пылесоса.
     * Проверяем:
     *  - объект не null
     *  - успешно проходит validate()
     *
     * put(id, vacuum):
     *  - если ID новый → просто добавляет
     *  - если ID уже был → заменяет старый объект новым
     */
    @Override
    public void add(VacuumCleaner vacuum) {
        if (vacuum != null && vacuum.validate()) {
            vacuums.put(vacuum.getId(), vacuum);
        }
        //Разбор:
        //
        //Проверяем, что объект не null и прошёл валидацию
        //
        //put(key, value):
        //
        //Если ID новый → добавляет пару в словарь
        //
        //Если ID уже есть → заменяет старый объект новым
        //
        //То есть добавление и обновление по ключу — одно и то же действие в Map.
    }
    /**
     * Получение пылесоса по ID.
     * Map.get(id) возвращает:
     *  - VacuumCleaner — если есть такой ключ
     *  - null — если нет
     */
    @Override
    public VacuumCleaner getById(int id) {
        return vacuums.get(id);
        //Map.get(id) возвращает объект по ключу
        //
        //Если ключа нет → возвращает null
        //
        //Это очень быстрый поиск, не нужно перебирать все элементы, как в списке.
    }
    /**
     * Обновление объекта.
     * Так как TreeMap хранит пары (id → vacuum),
     * метод update работает точно так же как add:
     * put() заменит объект с тем же ключом.
     */
    @Override
    public void update(VacuumCleaner vacuum) {
        if (vacuum != null && vacuum.validate()) {
            vacuums.put(vacuum.getId(), vacuum); // замена по ключу
        }
        //Реализован так же, как add()
        //
        //Если ключ уже есть → заменяет объект
        //
        //TreeMap сам управляет порядком элементов
    }
    /**
     * Удаление элемента по ID.
     * Map.remove(id) удаляет пару ключ→значение.
     */
    @Override
    public void delete(int id) {
        vacuums.remove(id);
        //Удаляем объект по ID
        //
        //Map.remove(key) удаляет пару ключ → значение
    }
    /**
     * Возвращение всех объектов хранилища.
     * Преобразуем vacuums.values() (коллекция значений) в новый ArrayList,
     * чтобы внешний код не мог изменить внутренние данные.
     */
    @Override
    public Collection<VacuumCleaner> getAll() {
        return new ArrayList<>(vacuums.values());
    }

    @Override
    public int size() {
        return vacuums.size();
    }
    /**
     * Полная очистка хранилища.
     * Удаляет все пары (id → vacuum).
     */
    @Override
    public void clear() {
        vacuums.clear();
    }
    /**
     * Проверка наличия элемента по ID.
     * Map.containsKey(id) возвращает true/false.
     */
    @Override
    public boolean contains(int id) {
        return vacuums.containsKey(id);
    }

    public Iterator<VacuumCleaner> iterator() {
        return vacuums.values().iterator();
        //vacuums.values() — это коллекция всех пылесосов (Collection<VacuumCleaner>), которые хранятся в словаре (TreeMap).
        //
        //.iterator() — создаёт итератор для этой коллекции.
//Итератор — это объект, который позволяет поэтапно пройтись по всем элементам коллекции
//
//Он умеет:
//
//hasNext() — проверить, есть ли следующий элемент
//
//next() — взять следующий элемент
//
//remove() — удалить текущий элемент (необязательно)
        //Зачем нужен метод iterator() в MapStorage
        //
        //Иногда нужно пройтись по всем пылесосам в хранилище, но не создавать копию списка, как делает getAll():
    //Метод iterator() возвращает самый быстрый способ перебрать все объекты, не создавая новый список.
        //
        //Особенно полезно, если у тебя очень большое хранилище и не хочется тратить память на копию.
    //Перебор нужен, когда нам нужно посмотреть или обработать каждый объект в хранилище.
        //
        //Примеры:
        //
        //вывести все пылесосы на экран
        //
        //посчитать их суммарную цену
        //
        //обновить какой-то параметр у всех объектов
        //
        //найти объекты по условию (например, все роботы)
        //
        //Итератор даёт удобный способ делать это по одному объекту за раз, не создавая лишние копии и не перегружая память.
    }

    public Set<Integer> getIds() {
        return vacuums.keySet();
        //Возвращает множество всех ключей (ID)
        //
        //TreeMap гарантирует, что ID будут отсортированы по возрастанию
    //То есть getIds() возвращает все ID пылесосов, которые сейчас лежат в хранилище.
    }
}
