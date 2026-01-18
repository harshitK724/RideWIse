package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DriverService {
    private Map<String, Driver> drivers = new HashMap<>();

    public void registerDriver(String id, String name, int x, int y) {
        Driver driver = new Driver(id, name, x, y);
        drivers.put(id, driver);
    }

    public Driver getDriver(String id) {
        return drivers.get(id);
    }

    public List<Driver> getAvailableDrivers() {
        return drivers.values().stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }
}