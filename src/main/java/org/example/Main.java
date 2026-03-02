package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("Студенты:");
        Set<Student> students = new HashSet<>();

        students.add(new Student("Леонардо", "МТ-50", 1, Arrays.asList(5, 5, 4)));
        students.add(new Student("Рафаэль", "МТ-50", 1, Arrays.asList(2, 2, 3)));
        students.add(new Student("Микеланджело", "ТТ-55", 2, Arrays.asList(3, 3, 3)));
        students.add(new Student("Донателло", "МТ-50", 1, Arrays.asList(4, 4, 4)));

        System.out.println("Все студенты:");
        printAllStudents(students);

        removeUnderachievers(students);
        System.out.println("\nОставшиеся студенты после удаления с низким баллом:");
        printAllStudents(students);


        promoteStudents(students);
        System.out.println("\nПереведены на следующий курс:");
        printAllStudents(students);


        System.out.println("\nСтуденты 2 курса:");
        printStudents(students, 2);


        System.out.println("\nТелефонный справочник");
        PhoneBook phoneBook = new PhoneBook();


        phoneBook.add("Леонардо", "111-11-11");
        phoneBook.add("Рафаэль", "222-22-22");
        phoneBook.add("Леонардо", "333-33-33");
        phoneBook.add("Донателло", "444-44-44");
        phoneBook.add("Рафаэль", "555-55-55");
        phoneBook.add("Микеланджело", "777-77-77");


        System.out.println("Записи справочника:");
        phoneBook.printAll();


        System.out.println("\nНомера Леонардо:" + phoneBook.get("Леонардо"));
        System.out.println("Номера Рафаэля:" + phoneBook.get("Рафаэль"));
        System.out.println("Номера Донателло:" + phoneBook.get("Донателло"));
        System.out.println("Номера Микеланджело: " + phoneBook.get("Микеланджело"));
        System.out.println("Телефоны неизвестной фамилии:" + phoneBook.get("Неосопианты"));
    }


    private static void printAllStudents(Set<Student> students) {
        for (Student s : students) {
            System.out.printf("%s, группа %s, курс %d, средний балл %.2f%n",
                    s.getName(), s.getGroup(), s.getCourse(), s.getAverageGrade());
        }
    }

    public static void removeUnderachievers(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getAverageGrade() < 3.0) {
                iterator.remove();
            }
        }
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student s : students) {
            if (s.getAverageGrade() >= 3.0) {
                s.setCourse(s.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Student s : students) {
            if (s.getCourse() == course) {
                System.out.println(s.getName());
            }
        }
    }
}

