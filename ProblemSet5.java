
package edu.monmouth.problemset5;

import java.time.LocalDate;
import edu.monmouth.campusvehicle.*;

public class ProblemSet5 {

    public static void main(String[] args) {

        // Requirement 7: Declare an array of CampusVehicle references
        CampusVehicle[] campusVehicles;

        // Requirement 8: Allocate memory for 6 references
        campusVehicles = new CampusVehicle[
                CampusVehicleConstants.PS5_NUMBER_OF_VEHICLES];

        // Requirement 5: Use the objects supplied by the professor

        ElectricGolfCart golfCart1 = new ElectricGolfCart(
                90, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);

        ElectricGolfCart golfCart2 = new ElectricGolfCart(
                80, "muGolf Cart 2", "Library", true, Color.GREEN);

        ElectricGolfCart golfCart3 = new ElectricGolfCart(
                15, "muGolf Cart 3", "Library", true, Color.GREEN);

        MaintenanceTruck maintenanceTruck1 = new MaintenanceTruck(
                LocalDate.now(), "muTruck 1", "Laurel Hall", true, Color.WHITE);

        MaintenanceTruck maintenanceTruck2 = new MaintenanceTruck(
                LocalDate.of(2026, 9, 1), "muTruck 2", "Laurel Hall", true, Color.WHITE);

        MaintenanceTruck maintenanceTruck3 = new MaintenanceTruck(
                LocalDate.of(2026, 11, 9), "muTruck 3", "Laurel Hall", true, Color.WHITE);

        // Requirement 9: Populate the array
        campusVehicles[0] = golfCart1;
        campusVehicles[1] = golfCart2;
        campusVehicles[2] = golfCart3;
        campusVehicles[3] = maintenanceTruck1;
        campusVehicles[4] = maintenanceTruck2;
        campusVehicles[5] = maintenanceTruck3;

        // Requirement 10: Print each CampusVehicle
        System.out.println("STEP 10: ALL CAMPUS VEHICLES");

        for (int i = 0; i < campusVehicles.length; i++) {
            System.out.println(campusVehicles[i]);
            System.out.println();
        }

        // Requirement 11: Invoke each CampusVehicle's checkOut()
        System.out.println("STEPS 11-12: CHECKOUT RESULTS");

        for (int i = 0; i < campusVehicles.length; i++) {

            System.out.println("ID: " + campusVehicles[i].getId());

            campusVehicles[i].checkOut();

            // Requirement 12: Print availability after checkout
            System.out.println("Available after checkout: "
                    + campusVehicles[i].isAvailable());

            // Determine if the vehicle is still available
            if (campusVehicles[i].isAvailable()) {

                // Determine the type of CampusVehicle
                if (campusVehicles[i] instanceof MaintenanceTruck) {

                    MaintenanceTruck truck =
                            (MaintenanceTruck) campusVehicles[i];

                    truck.setLastCheckUp(LocalDate.now());

                    System.out.println("Last Check Up updated to: "
                            + truck.getLastCheckUp());

                } else if (campusVehicles[i] instanceof ElectricGolfCart) {

                    ElectricGolfCart cart =
                            (ElectricGolfCart) campusVehicles[i];

                    cart.setBatteryLevel(
                            CampusVehicleConstants.RECHARGED_BATTERY_LEVEL);

                    System.out.println("Battery Level updated to: "
                            + cart.getBatteryLevel());
                }

                // Attempt checkout again
                campusVehicles[i].checkOut();

                // Print availability after the second checkout
                System.out.println("Available after second checkout: "
                        + campusVehicles[i].isAvailable());

                // Determine if the second checkout was successful
                if (!campusVehicles[i].isAvailable()) {
                    System.out.println("Checkout successful.");
                } else {
                    System.out.println("Checkout unsuccessful.");
                }

            } else {
                System.out.println("Checkout successful.");
            }

            System.out.println();
        }
    }

    @Override
    public String toString() {
        return "ProblemSet5";
    }
}

