package com.akindu.vehicle.core;

import com.akindu.vehicle.model.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VehicleManager {
    private final List<Vehicle> vehicles = new ArrayList<>();

    public VehicleManager(Object ignored) { }

    public void load() { /* simplified: no persistence */ }

    public void add(Vehicle v) {
        vehicles.add(v);
    }

    public List<Vehicle> listAll() {
        return Collections.unmodifiableList(vehicles);
    }

    public boolean removeByIndex(int index1Based) {
        int idx = index1Based - 1;
        if (idx < 0 || idx >= vehicles.size()) return false;
        vehicles.remove(idx);
        return true;
    }
}