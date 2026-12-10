package com.lastma.data.repositories;

import com.lastma.data.models.Driver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DriverRepositoryImplTest {

    @Test
    public void testThatWhenICheckCountOfRepository_CountIsZero() {
        DriverRepositoryImpl driverRepository = new DriverRepositoryImpl();
        assertEquals(0L, driverRepository.count());
    }

    @Test
    public void testThatWhenISaveDriver_CountIsOne() {
        DriverRepositoryImpl driverRepository = new DriverRepositoryImpl();
        Driver newDriver = new Driver();
        newDriver.setFullName("New Driver");
        newDriver.setEmail("driver@gmail.com");
        newDriver.setPassword("password");
        newDriver.setPhoneNumber("123456789");
        driverRepository.save(newDriver);
        assertEquals(1L, driverRepository.count());
    }

    @Test
    public void testThatWhenDriverIsSaved_IdIsSet() {
        DriverRepositoryImpl driverRepository = new DriverRepositoryImpl();
        Driver newDriver = new Driver();
        newDriver.setFullName("New Driver");
        newDriver.setEmail("driver@gmail.com");
        newDriver.setPassword("password");
        newDriver.setPhoneNumber("123456789");
        Driver savedDriver = driverRepository.save(newDriver);
        assertNotNull(savedDriver.getId());
    }

    @Test
    public void testThatWhenIFindDriverById_DriverIsFound() {
        DriverRepositoryImpl driverRepository = new DriverRepositoryImpl();
        Driver newDriver = new Driver();
        newDriver.setFullName("New Driver");
        newDriver.setEmail("driver@gmail.com");
        newDriver.setPassword("password");
        newDriver.setPhoneNumber("123456789");
        Driver savedDriver = driverRepository.save(newDriver);
        String id = savedDriver.getId();
        Driver foundDriver = driverRepository.findBy(id);
        assertSame(savedDriver, foundDriver);
    }


}