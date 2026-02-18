package org.example;

public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "Samsung Corp.", "Korea", true, 20260101, 10000);
        productsArray[1] = new Product("Honor Magic 6 pro", "Honor Corp.", "China", false, 20250101, 11000);
        productsArray[2] = new Product("Xiaomi Mi 14", "Xiaomi Corp.", "China", true, 20240101, 12000);
        productsArray[3] = new Product("Sony Xperia Ray", "Sony Corporation", "Japan", false, 20230101, 13000);
        productsArray[4] = new Product("Apple Iphone 5s", "Apple Inc.", "USA", true, 20220101, 14000);

        for (Product product : productsArray) {
            product.printInfo();
        }
    }
}