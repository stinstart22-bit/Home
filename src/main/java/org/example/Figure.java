package org.example;

public interface Figure {
    double[] getSides();

    default double getPerimeter() {
        double[] sides = getSides();
        double sum = 0;
        for (double side : sides) {
            sum += side;
        }
        return sum;
    }

    double getArea();
    String getFillColor();
    String getBorderColor();
}
