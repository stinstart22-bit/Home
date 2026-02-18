package org.example;

public class Product {
    String name;
    String manufacturer;
    String country;
    boolean isReserved;
    int productionData;
    int price;

    public Product(String name, String manufacturer, String country,
                   boolean isReserved, int productionData, int price) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.country = country;
        this.isReserved = isReserved;
        this.productionData = productionData;
        this.price = price;
    }

    public void printInfo() {
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionData);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна: " + country);
        System.out.println("Цена: " + price);
        System.out.println("Забронирован: " + (isReserved ? "да" : "нет"));
    }
}