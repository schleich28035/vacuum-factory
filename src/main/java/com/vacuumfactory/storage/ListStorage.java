package com.vacuumfactory.storage;

import com.vacuumfactory.model.VacuumCleaner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/**
 * Хранилище на основе List
 */
public class ListStorage extends AbstractStorage {
    //extends
    //
    //Ключевое слово extends — это основа ООП.
    //
    //Оно означает:
    //
    //👉 класс ListStorage является наследником класса AbstractStorage
    //
    //То есть:
    //
    //он расширяет AbstractStorage
    //
    //он должен реализовать ВСЕ абстрактные методы AbstractStorage
    //
    //он может добавлять свои собственные методы
    //Это конкретная реализация твоего абстрактного AbstractStorage.
    //Здесь хранилищем для пылесосов является обычный List → ArrayList.
    //
    //То есть все объекты VacuumCleaner мы просто кладём в память программы.
    private List<VacuumCleaner> vacuums;

    //<VacuumCleaner>?
    //
    //Это generic-параметр — тип элементов внутри списка.
    //
    //То есть в список МОЖНО класть только объекты класса VacuumCleaner.

    //List — это интерфейс в Java, представляющий список элементов, расположенных в порядке добавления.
    //
    //Похож на массив, но:
    //
    //его можно расширять
    //
    //можно добавлять и удалять элементы
    //
    //можно получить элемент по индексу

    //Это наш склад, место, где реально хранятся пылесосы.
    //Это список объектов VacuumCleaner.

    //Обрати внимание: в этой строке список ещё НЕ создаётся.
    //
    //Он только объявлен.

    public ListStorage() {
        this.vacuums = new ArrayList<>();
        //Когда создаётся хранилище — создаётся пустой список.
        //То есть сейчас наш склад пустой.
    }

    @Override
    public void add(VacuumCleaner vacuum) {
        if (vacuum != null && vacuum.validate()) {
            vacuums.add(vacuum);
            //Объяснение:
            //
            //Проверяем, что объект не null
            //
            //Проверяем, что объект валидный (метод validate() внутри VacuumCleaner)
            //
            //Если всё ок → кладём в список
            //
            //То есть этот метод — входные ворота на склад.
        }
    }

    @Override
    public VacuumCleaner getById(int id) {
        for (VacuumCleaner vacuum : vacuums) {
            if (vacuum.getId() == id) {
                return vacuum;
                //Работает как:
                //
                //идём по списку
                //
                //сравниваем ID
                //
                //нашли → возвращаем объект
                //
                //не нашли → null
                //
                //Это обычный линейный поиск.
            }
        }
        return null;
    }

    @Override
    public void update(VacuumCleaner vacuum) {
        if (vacuum == null || !vacuum.validate()) return;

        for (int i = 0; i < vacuums.size(); i++) {
            if (vacuums.get(i).getId() == vacuum.getId()) {
                vacuums.set(i, vacuum);
                return;
                //Как работает:
                //
                //Идём по списку
                //
                //Ищем объект с таким же ID
                //
                //Если нашли → заменяем старый объект новым (set(i, vacuum))
                //
                //То есть обновление здесь — это замена по ID.
            }
        }
    }

    @Override
    public void delete(int id) {
        Iterator<VacuumCleaner> iterator = vacuums.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getId() == id) {
                iterator.remove();
                return;
                //Зачем используется Iterator, а не обычный цикл?
                //Потому что удалять элементы из списка внутри foreach цикла нельзя — будет ошибка ConcurrentModificationException.
                //
                //Iterator позволяет безопасно удалять.
            }
        }
    }

    @Override
    public Collection<VacuumCleaner> getAll() {
        return new ArrayList<>(vacuums);
        //Нюанс:
        //возвращается копия списка, а не сам список.
        //
        //Зачем так?
        //
        //Чтобы внешний код не мог случайно изменить наш внутренний список.
    }

    @Override
    public int size() {
        return vacuums.size();
        //Простая операция: сколько пылесосов сейчас в хранилище.
    }

    @Override
    public void clear() {
        vacuums.clear();
        //Удаляет абсолютно всё.
    }

    @Override
    public boolean contains(int id) {
        return getById(id) != null;
        //Логично:
        //если поиск по ID вернул объект → значит он есть.
    }

    public Iterator<VacuumCleaner> iterator() {
        return vacuums.iterator();
        //Позволяет клиентскому коду вручную перебирать элементы.
        //
        //Это не часть интерфейса хранилища — дополнительная удобная функция.
    }
}
