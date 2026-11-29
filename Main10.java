public class Main10 {

    public static void main(String[] args) {

        VehicleDAO dao = new VehicleDAO();

        Vehicle v1 = new Car(
            101, "Swift", 2000, "Available"
        );

        Vehicle v2 = new Bike(
            102, "Honda", 800, "Available"
        );

        Vehicle v3 = new Truck(
            103, "Tata Truck", 5000, "Available"
        );

        Vehicle v4 = new Car(
            104, "Hyundai", 2500, "Available"
        );

        Vehicle v5 = new Bike(
            105, "Yamaha", 1000, "Available"
        );

        dao.insertVehicle(v1);
        dao.insertVehicle(v2);
        dao.insertVehicle(v3);
        dao.insertVehicle(v4);
        dao.insertVehicle(v5);

        dao.displayAvailableVehicles();

        dao.searchVehicle(101);

        dao.updateAvailability(102, "Rented");

        dao.displayAvailableVehicles();

        System.out.println("Vehicle Rental Charges");

        Vehicle[] vehicles = {v1, v2, v3};

        int days = 3;

        for (Vehicle v : vehicles) {

            System.out.println("\nVehicle Name: " +
                v.getVehicleName());

            System.out.println("Vehicle Type: " +
                v.getVehicleType());

            System.out.println("Rent Per Day: " +
                v.getRentPerDay());

            System.out.println("Rental Days: " + days);

            System.out.println("Total Rent: " +
                v.calculateRent(days));
        }
    }
}