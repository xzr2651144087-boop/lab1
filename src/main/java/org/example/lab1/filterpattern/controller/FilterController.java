package org.example.lab1.filterpattern.controller;

import org.example.lab1.filterpattern.Filter1;
import org.example.lab1.filterpattern.Filter2;
import org.example.lab1.filterpattern.entity.Data;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class FilterController {

    @GetMapping("/filter/do")
    public Map<String, String> filterDo(String value, boolean filter1, boolean filter2) {
        Data data = new Data();
        data.setValue(value == null ? "" : value);

        if (filter1) {
            Filter1 filter1Processor = new Filter1();
            data = filter1Processor.filter(data);
        }

        if (filter2) {
            Filter2 filter2Processor = new Filter2();
            data = filter2Processor.filter(data);
        }

        Map<String, String> result = new HashMap<>();
        result.put("result", data.getValue());
        return result;
    }
}
