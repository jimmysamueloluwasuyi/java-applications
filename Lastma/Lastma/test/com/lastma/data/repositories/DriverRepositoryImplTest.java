package com.lastma.data.repositories;

import com.lastma.data.models.Driver;
import org.junit.Test;

import static org.junit.Assert.*;

public class DriverRepositoryImplTest {

    @Test
    public void testThatWhenICheckCountOfRepository_TheCountIsZero() {
        DriverRepositoryImpl DriverRepository = new DriverRepositoryImpl();
        assertEquals(0L, DriverRepository.count());
    }

    @Test
    public void testThatWhenISaveDriver_TheCountIsOne() {
        DriverRepositoryImpl DriverRepository = new DriverRepositoryImpl();
        Driver newDriver = new Driver();
        newDriver.setFullName("New Driver");
        newDriver.setEmail("driver@gmail.com");
        newDriver.setPhoneNumber("1234567890");
        newDriver.setAddress("New Address");
        newDriver.setPassword("123456789");
        DriverRepository.save(newDriver);
        assertEquals(1L, DriverRepository.count());

    }

    @Test
    public void testThatWhenDriverIsSaved_IdIsSet() {
        DriverRepositoryImpl DriverRepository = new DriverRepositoryImpl();
        Driver newDriver = new Driver();
        newDriver.setFullName("New Driver");
        newDriver.setEmail("driver@gmail.com");
        newDriver.setPhoneNumber("1234567890");
        newDriver.setAddress("New Address");
        newDriver.setPassword("123456789");
        Driver savedDriver = DriverRepository.save(newDriver);
        assertNotNull(savedDriver.getId());
    }

    @Test
    public void testThatWhenIFindDriverById_DriverIsFound() {
        DriverRepositoryImpl DriverRepository = new DriverRepositoryImpl();
        Driver newDriver = new Driver();
        newDriver.setFullName("New Driver");
        newDriver.setEmail("driver@gmail.com");
        newDriver.setPhoneNumber("1234567890");
        newDriver.setAddress("New Address");
        newDriver.setPassword("123456789");
        Driver savedDriver = DriverRepository.save(newDriver);
        String id = savedDriver.getId();
        Driver foundDriver = DriverRepository.findBy(id);
        assertSame(savedDriver, foundDriver);
    }
}

