package edu.monmouth.campusvehicle;

public class ElectricGolfCart extends CampusVehicle {

    // Attribute
    private int batteryLevel;

    // Constructor
    public ElectricGolfCart(int batteryLevel, String id,
                            String location, boolean available,
                            Color color) {

        super(id, location, available, color);
        setBatteryLevel(batteryLevel);
    }

    // Battery level accessor
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // Battery level mutator
    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    // Check out only if available and battery level is greater than 20
    @Override
    public void checkOut() {
        if (isAvailable()
                && batteryLevel > CampusVehicleConstants.MIN_CHECKOUT_BATTERY) {

            super.checkOut();
        }
    }

    // Return all attributes of the ElectricGolfCart
    @Override
    public String toString() {
        return "ElectricGolfCart\n" + super.toString()
                + "\nBattery Level: " + batteryLevel;
    }
}
