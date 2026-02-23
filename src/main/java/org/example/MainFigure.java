package org.example;

public class MainFigure {
    public static void main(String[] args) {
        Figure[] figures = new Figure[3];

        figures[0] = new Circle(5, "Синий", "Желтый");
        figures[1] = new Rectangle(4, 6, "Красный", "Зеленый");
        figures[2] = new Triangle(3, 4, 5, "Оранжевый", "Белый");

        for (int i = 0; i < figures.length; i++) {
            System.out.println("Фигура " + (i + 1) + ":");
            System.out.println("  Периметр: " + figures[i].getPerimeter());
            System.out.println("  Площадь: " + figures[i].getArea());
            System.out.println("  Цвет заливки: " + figures[i].getFillColor());
            System.out.println("  Цвет границы: " + figures[i].getBorderColor());
            System.out.println();
        }
    }
}
