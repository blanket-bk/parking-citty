package com.parkingcity.app;

import com.parkingcity.dao.VehicleDAO;
import com.parkingcity.model.vehicle;

public class MainApp {
    public static void main1(String[] args) {
        System.out.println("Probando 🚗");
    }


    public static void main(String[] args) {

        VehicleDAO dao = new VehicleDAO();

        // INSERTAR
        vehicle vehicle = new vehicle(0, "ABC123", "Car", 5000);
        dao.createVehicle(vehicle);

        // CONSULTAR
        System.out.println("Lista de vehículos:");
        dao.getAllVehicles().forEach(v ->
                System.out.println(v.getPlate() + " - " + v.getType())
        );

        // ACTUALIZAR (usa ID que exista en tu BD)
        vehicle.setId(1);
        vehicle.setPlate("XYZ999");
        dao.updateVehicle(vehicle);

        // ELIMINAR (usa ID válido)
        dao.deleteVehicle(1);
    }
}