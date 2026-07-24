package com.example.lab05;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CoffeeService {
    private final List<Coffee> coffees = new ArrayList<>();
    private Long nextId = 1L;

    public CoffeeService() {
        // เพิ่มข้อมูลตัวอย่าง 2 รายการตามโจทย์กำหนด
        createCoffee(new Coffee(null, "Espresso", 45.0));
        createCoffee(new Coffee(null, "Latte", 55.0));
    }

    public List<Coffee> getAllCoffees() {
        return coffees;
    }

    public Coffee getCoffeeById(Long id) {
        return coffees.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Coffee createCoffee(Coffee coffee) {
        coffee.setId(nextId++);
        coffees.add(coffee);
        return coffee;
    }

    public Coffee updateCoffee(Long id, Coffee updatedCoffee) {
        Coffee coffee = getCoffeeById(id);
        if (coffee != null) {
            coffee.setName(updatedCoffee.getName());
            coffee.setPrice(updatedCoffee.getPrice());
            return coffee;
        }
        return null;
    }

    public boolean deleteCoffee(Long id) {
        return coffees.removeIf(c -> c.getId().equals(id));
    }
}