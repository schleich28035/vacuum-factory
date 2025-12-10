package com.vacuumfactory.model;
//Что это?
//
//package — ключевое слово Java.
//
//Оно говорит:
//"Этот файл принадлежит пакету com.vacuumfactory.model".
//
//Пакет = папка на диске → com/vacuumfactory/model/.
//
//Это организационная структура проекта.
//Если бы пакет был другой — импортировать этот класс пришлось бы через другое имя.
import java.util.Date;

/**
 * Абстрактный класс для всех продуктов фабрики
 */
public abstract class AbstractProduct {
    protected int id;
    protected String type;
    protected String model;
    protected Date manufactureDate;
    protected double price;

    public AbstractProduct() {}

    public AbstractProduct(int id, String type, String model, Date manufactureDate, double price) {
        this.id = id;
        //this.id = id
        //— это значит:
        //→ поле id текущего объекта,
        //← присвоить значение из параметра id.
        //
        //this = ссылка на текущий объект.
        this.type = type;
        this.model = model;
        this.manufactureDate = manufactureDate;
        this.price = price;
    }

    // Абстрактные методы
    public abstract String getProductInfo();
    public abstract boolean validate();

    // Геттеры и сеттеры
    //Геттер:
    //Возвращает значение поля id.
    //сеттер
    //Меняет значение поля id.
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Date getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(Date manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public abstract String toString();
    //Переопределение метода toString()
    //→ @Override
    //
    //Это означает:
    //
    //«Этот метод должен переопределить метод родительского класса (Object).
    //Но я его не реализую — я заставлю это сделать позже наследников.»
    //Здесь НИЧЕГО НЕ ВЫПОЛНЯЕТСЯ в смысле выполнения программы.
    //
    //Мы просто задаём требование:
    //
    //AbstractProduct сам не умеет превращать себя в строку
    //
    //но любой его потомок обязан уметь
}
