package org.example.lab1.filterpattern;

import org.example.lab1.filterpattern.entity.Data;

public class Filter2 {
    public Data filter(Data data) {
        String value = data.getValue().toUpperCase();
        data.setValue(value);
        return data;
    }
}