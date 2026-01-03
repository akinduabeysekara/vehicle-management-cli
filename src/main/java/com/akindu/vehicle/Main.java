package com.akindu.vehicle;

import com.akindu.vehicle.core.VehicleManager;
import com.akindu.vehicle.storage.FileHandler;
import com.akindu.vehicle.ui.ConsoleUI;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler(Path.of("vehicles.csv"));
        VehicleManager manager = new VehicleManager(fileHandler);
        manager.load();
        ConsoleUI ui = new ConsoleUI(manager);
        ui.start();
    }
}
