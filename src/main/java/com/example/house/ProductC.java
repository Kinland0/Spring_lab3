package com.example.house;

class ProductC implements Storable {
    @Override
    public void goToWarehouse(Warehouse warehouse) {
        warehouse.put(this);
    }
}