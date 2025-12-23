package com.example.house;

class ProductB implements Storable {
    @Override
    public void goToWarehouse(Warehouse warehouse) {
        warehouse.put(this);
    }
}