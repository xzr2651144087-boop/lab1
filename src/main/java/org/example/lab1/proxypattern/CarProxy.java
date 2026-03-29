package org.example.lab1.proxypattern;

import org.example.lab1.proxypattern.entity.Car;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CarProxy {
    private final List<Car> carList = new ArrayList<>();

    public CarProxy() {
        carList.add(new Car("Toyota Camry", "98000"));
        carList.add(new Car("Honda Civic", "86000"));
        carList.add(new Car("Volkswagen Passat", "112000"));
    }

    public void add(Car car) {
        Car existing = find(car.getBrand());
        if (existing != null) {
            existing.setPrice(car.getPrice());
            return;
        }
        carList.add(car);
    }

    public void remove(String brand) {
        Iterator<Car> iterator = carList.iterator();
        while (iterator.hasNext()) {
            Car car = iterator.next();
            if (car.getBrand().equalsIgnoreCase(brand)) {
                iterator.remove();
                return;
            }
        }
    }

    public Car find(String brand) {
        for (Car car : carList) {
            if (car.getBrand().equalsIgnoreCase(brand)) {
                return car;
            }
        }
        return null;
    }

    public List<Car> list() {
        return new ArrayList<>(carList);
    }
}
