package com.lastma.data.repositories;

import com.lastma.data.models.Driver;

public interface DriverRepository {

    long count();

    Driver save(Driver driver);

    Driver findBy(String id);

    void delete(Driver driver);

    void deleteAll();
}