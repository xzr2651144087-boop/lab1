package org.example.lab1.filterpattern;

import org.example.lab1.filterpattern.entity.Data;

public class Filter1 {
    public Data filter(Data data) {
        String value = data.getValue().replaceAll("[^a-zA-Z0-9]", "");
        data.setValue(value);
        return data;
    }
}