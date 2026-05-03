package com.parkingcity.dao;

import com.parkingcity.config.DatabaseConnection;
import com.parkingcity.model.vehicle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {

    // CREATE
    public void createVehicle(vehicle vehicle) {
        String query = "INSERT INTO vehicle (plate, type, price_per_hour) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, vehicle.getPlate());
            stmt.setString(2, vehicle.getType());
            stmt.setDouble(3, vehicle.getPricePerHour());

            stmt.executeUpdate();
            System.out.println("Vehículo insertado correctamente 🚗");

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    // READ
    public List<vehicle> getAllVehicles() {
        List<vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicle";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                vehicle vehicle = new vehicle(
                        rs.getInt("id"),
                        rs.getString("plate"),
                        rs.getString("type"),
                        rs.getDouble("price_per_hour")
                );
                vehicles.add(vehicle);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }

        return vehicles;
    }

    // UPDATE
    public void updateVehicle(vehicle vehicle) {
        String query = "UPDATE vehicle SET plate=?, type=?, price_per_hour=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, vehicle.getPlate());
            stmt.setString(2, vehicle.getType());
            stmt.setDouble(3, vehicle.getPricePerHour());
            stmt.setInt(4, vehicle.getId());

            stmt.executeUpdate();
            System.out.println("Vehículo actualizado 🔄");

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    // DELETE
    public void deleteVehicle(int id) {
        String query = "DELETE FROM vehicle WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Vehículo eliminado ❌");

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}
