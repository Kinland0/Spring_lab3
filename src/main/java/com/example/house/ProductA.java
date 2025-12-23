package com.example.house;

class ProductA implements Storable {
    @Override
    public void goToWarehouse(Warehouse warehouse) {
        warehouse.put(this);
    }
}