import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VehicleDAO {

    public void insertVehicle(Vehicle v) {

        String query =
            "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, v.getVehicleId());
            ps.setString(2, v.getVehicleName());
            ps.setString(3, v.getVehicleType());
            ps.setDouble(4, v.getRentPerDay());
            ps.setString(5, v.getAvailability());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle added successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void displayAvailableVehicles() {

        String query =
            "SELECT * FROM vehicles WHERE availability = 'Available'";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Available Vehicles -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Vehicle ID: " +
                    rs.getInt("vehicleId"));

                System.out.println("Vehicle Name: " +
                    rs.getString("vehicleName"));

                System.out.println("Vehicle Type: " +
                    rs.getString("vehicleType"));

                System.out.println("Rent Per Day: " +
                    rs.getDouble("rentPerDay"));

                System.out.println("Availability: " +
                    rs.getString("availability"));

            }

            if (!found) {
                System.out.println("No available vehicles!");
            }

          

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void searchVehicle(int vehicleId) {

        String query =
            "SELECT * FROM vehicles WHERE vehicleId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, vehicleId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n----- Vehicle Found -----");

                System.out.println("Vehicle ID: " +
                    rs.getInt("vehicleId"));

                System.out.println("Vehicle Name: " +
                    rs.getString("vehicleName"));

                System.out.println("Vehicle Type: " +
                    rs.getString("vehicleType"));

                System.out.println("Rent Per Day: " +
                    rs.getDouble("rentPerDay"));

                System.out.println("Availability: " +
                    rs.getString("availability"));

            } else {

                System.out.println("Vehicle not found!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void updateAvailability(int vehicleId, String availability) {

        String query =
            "UPDATE vehicles SET availability = ? WHERE vehicleId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, availability);
            ps.setInt(2, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle availability updated successfully!");
            } else {
                System.out.println("Vehicle ID not found!");
            }

       
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deleteVehicle(int vehicleId) {

        String query =
            "DELETE FROM vehicles WHERE vehicleId = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, vehicleId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle deleted successfully!");
            } else {
                System.out.println("Vehicle ID not found!");
            }

        
        } catch (Exception e) {

           System.out.println("ERROR!!!!!");
        }
    }
}