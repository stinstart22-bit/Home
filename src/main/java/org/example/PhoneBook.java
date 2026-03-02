
package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private Map<String, List<String>> records;

    public PhoneBook() {
        records = new HashMap<>();
    }


    public void add(String surname, String phone) {
        records.computeIfAbsent(surname, k -> new ArrayList<>()).add(phone);
    }


    public List<String> get(String surname) {
        return records.getOrDefault(surname, new ArrayList<>());
    }


    public void printAll() {
        for (Map.Entry<String, List<String>> entry : records.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
