package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import java.util.HashMap;
import java.util.Map;

public class RiderService {
    private Map<String, Rider> riders = new HashMap<>();

    public void registerRider(String id, String name, int x, int y) {
        Rider rider = new Rider(id, name, x, y);
        riders.put(id, rider);
    }

    public Rider getRider(String id) {
        return riders.get(id);
    }
}