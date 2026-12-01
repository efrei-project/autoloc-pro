package vehicles;

import interfaces.Maintainable;

public class Bike extends Vehicle implements Maintainable {
    private int engine;
    private int nextRevisionKm = KM_BETWEEN_MAINTENANCES;

    public Bike(final String licensePlate, final String brand, final String model, final double dailyRate, final int engine) {
        super(licensePlate, brand, model, dailyRate);
        System.out.println("Constructeur d'initialisation appelé - BIKE");

        this.engine = engine;
    }

    public boolean exceeds125cc() {
        return engine > 125;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" %d cm3", this.engine);
    }

    @Override
    public double rentalRate(int days) {
        return days * dailyRate;
    }

    @Override
    public String getCategory() {
        return "BIKE";
    }

    public int getNextRevisionKm() {
        return nextRevisionKm;
    }

    @Override
    public void scheduleMaintenance(int nextMaintenanceKm) {
        this.nextRevisionKm = nextMaintenanceKm;
    }

    @Override
    public boolean needsMaintenance() {
        return mileage >= nextRevisionKm;
    }

    @Override
    public void performMaintenance() {
        condition = VehiculeCondition.MAINTENANCE;
        log("MAINTENANCE EFFECTUÉE à " + mileage + " km");
        nextRevisionKm = mileage + KM_BETWEEN_MAINTENANCES;
        condition = VehiculeCondition.AVAILABLE;
    }
}
