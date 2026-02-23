package org.example;

public class Cat extends Animal {
    private boolean isFull;

    public Cat(String name) {
        super(name);
        this.isFull = false;
    }

    public void run(int distance) {
        if (distance <= 200) {
            super.run(distance);
        } else {
            System.out.println(name + " не может пробежать");
        }
    }

    public void swim(int distance) {
        System.out.println(name + " не умеет плавать");
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.decreaseFood(amount)) {
            isFull = true;
            System.out.println(name + " хватило еды ");
        } else {
            isFull = false;
            System.out.println(name + " не хватило еды");
        }
    }
    public boolean isFull() {
        return isFull;
    }
}