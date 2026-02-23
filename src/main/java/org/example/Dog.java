package org.example;

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    public void run(int distance) {
        if (distance <= 500) {
            super.run(distance);
        } else {
            System.out.println(name + " не может пробежать");
        }
    }

    public void swim(int distance) {
        if (distance <= 10) {
            super.swim(distance);
        } else {

            System.out.println(name + " не умеет плавать");
        }
    }
}