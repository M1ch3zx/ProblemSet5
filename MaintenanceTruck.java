package edu.monmouth.campusvehicle;

import java.time.LocalDate;

public class MaintenanceTruck extends CampusVehicle {

    // Attribute
    private LocalDate lastCheckUp;

    // Constructor
    public MaintenanceTruck(LocalDate lastCheckUp, String id,
                            String location, boolean available,
                            Color color) {

        super(id, location, available, color);
        setLastCheckUp(lastCheckUp);
    }

    // Last checkup accessor
    public LocalDate getLastCheckUp() {
        return lastCheckUp;
    }

    // Last checkup mutator
    public void setLastCheckUp(LocalDate lastCheckUp) {
        this.lastCheckUp = lastCheckUp;
    }

    // Check out only if available and inspected less than 10 days ago
    @Override
    public void checkOut() {

        LocalDate today = LocalDate.now();

        if (isAvailable()
                && lastCheckUp != null
                && !lastCheckUp.isAfter(today)
                && lastCheckUp.isAfter(
                    today.minusDays(CampusVehicleConstants.MAX_CHECKUP_DAYS))) {

            super.checkOut();
        }
    }

    // Return all attributes of the MaintenanceTruck
    @Override
    public String toString() {
        return "MaintenanceTruck\n" + super.toString()
                + "\nLast Check Up: " + lastCheckUp;
    }
}

