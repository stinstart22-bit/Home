package org.example;


public class Main {
    public static void main(String[] args) {
        Cat[] cats = new Cat[5];
        cats[0] = new Cat("Белик");
        cats[1] = new Cat("Серик");
        cats[2] = new Cat("Зеленик");
        cats[3] = new Cat("Фиолетик");
        cats[4] = new Cat("Желтик");

        Bowl bowl = new Bowl(30);

        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(bowl, 25);
        }

        bowl.addFood(50);
        System.out.println("Добавили еды. Теперь в миске: " + bowl.getFoodAmount());

        for (int i = 0; i < cats.length; i++) {
            System.out.println(cats[i].name + " сыт? " + cats[i].isFull());
        }
    }
}