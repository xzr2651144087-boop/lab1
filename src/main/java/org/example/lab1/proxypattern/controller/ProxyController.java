package org.example.lab1.proxypattern.controller;

import org.example.lab1.proxypattern.CarProxy;
import org.example.lab1.proxypattern.entity.Car;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ProxyController {

    private final CarProxy proxy = new CarProxy();

    @GetMapping("/proxy/regist")
    public Map<String, String> regist(String brand, String price) {
        Map<String, String> result = new HashMap<>();
        if (isBlank(brand) || isBlank(price)) {
            result.put("message", "\u54c1\u724c\u548c\u4ef7\u683c\u4e0d\u80fd\u4e3a\u7a7a\u3002");
            return result;
        }

        Car car = new Car();
        car.setBrand(brand.trim());
        car.setPrice(price.trim());
        proxy.add(car);
        result.put("message", "\u5df2\u4fdd\u5b58\u8f66\u8f86\u4fe1\u606f\uff1a" + brand.trim() + "\uff0c\u4ef7\u683c\u4e3a " + price.trim() + "\u3002");
        return result;
    }

    @GetMapping("/proxy/delete")
    public Map<String, String> delete(String brand) {
        Map<String, String> result = new HashMap<>();
        if (isBlank(brand)) {
            result.put("message", "\u8bf7\u8f93\u5165\u8981\u5220\u9664\u7684\u8f66\u8f86\u54c1\u724c\u3002");
            return result;
        }

        Car car = proxy.find(brand.trim());
        if (car != null) {
            proxy.remove(brand.trim());
            result.put("message", "\u5df2\u5220\u9664\u8f66\u8f86\uff1a" + brand.trim() + "\u3002");
            return result;
        }

        result.put("message", "\u672a\u67e5\u8be2\u5230\u8be5\u8f66\u8f86\u4fe1\u606f\u3002");
        return result;
    }

    @GetMapping("/proxy/find")
    public Map<String, String> find(String brand) {
        Map<String, String> result = new HashMap<>();
        if (isBlank(brand)) {
            result.put("message", "\u8bf7\u8f93\u5165\u8981\u67e5\u8be2\u7684\u8f66\u8f86\u54c1\u724c\u3002");
            return result;
        }

        Car car = proxy.find(brand.trim());
        if (car != null) {
            result.put("message", "\u67e5\u8be2\u7ed3\u679c\uff1a\u54c1\u724c\u4e3a " + car.getBrand() + "\uff0c\u4ef7\u683c\u4e3a " + car.getPrice() + "\u3002");
            return result;
        }

        result.put("message", "\u672a\u67e5\u8be2\u5230\u8be5\u8f66\u8f86\u4fe1\u606f\u3002");
        return result;
    }

    @GetMapping("/proxy/list")
    public Map<String, List<Car>> list() {
        Map<String, List<Car>> result = new HashMap<>();
        result.put("cars", proxy.list());
        return result;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
