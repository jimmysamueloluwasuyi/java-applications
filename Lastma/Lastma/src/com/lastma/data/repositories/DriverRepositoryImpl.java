package com.lastma.data.repositories;

import com.lastma.data.models.Driver;

import java.util.ArrayList;
import java.util.List;

public class DriverRepositoryImpl implements DriverRepository {
    private static List<Driver> drivers = new ArrayList<>();

    @Override
    public long count() {
        return drivers.size();
    }

    @Override
    public Driver save(Driver driver) {
        driver.setId("" + generateId());
        drivers.add(driver);
        return driver;
    }

    @Override
    public Driver findBy(String id) {
        for (int index = 0; index < drivers.size(); index++) {
            if (drivers.get(index).getId().equals(id)) {
                return drivers.get(index);
            }
        }
        return null;
    }

    @Override
    public void delete(Driver driver) {

    }


    @Override
    public void deleteAll() {
        drivers.clear();
    }

    private int generateId() {
        return drivers.size() + 1;
    }
}