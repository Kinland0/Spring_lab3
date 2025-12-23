package com.example.house;

import org.springframework.stereotype.Component;

@Component
public class Warehouse {
    private final java.util.List<Storable> items = new java.util.ArrayList<>();

    public void put(Storable item) {
        items.add(item);
        System.out.println("Предмет " + item.getClass().getSimpleName() + " помещен на склад");
    }

    public Storable get(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IndexOutOfBoundsException("Индекс за пределами диапазона");
        }
        return items.remove(index);
    }

    public int size() {
        return items.size();
    }
}