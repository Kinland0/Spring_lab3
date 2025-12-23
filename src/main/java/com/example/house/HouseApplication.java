package com.example.house;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class HouseApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(HouseApplication.class, args);

        Warehouse warehouse = context.getBean(Warehouse.class);

        System.out.println("\n=== Testing put() ===");
        ProductA productA = new ProductA();
        productA.goToWarehouse(warehouse);

        System.out.println("\n=== Testing get() ===");
        try {
            Storable item = warehouse.get(0);
            System.out.println("Retrieved: " + item.getClass().getSimpleName());
        } catch (Exception e) {
            System.out.println("Error during get(): " + e.getMessage());
        }

        System.out.println("\n=== Testing get() with invalid index ===");
        try {
            Storable item = warehouse.get(10);
        } catch (Exception e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
    }
}