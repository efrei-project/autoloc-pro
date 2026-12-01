package vehicles;

import interfaces.Maintainable;

public class Utility extends Vehicle implements Maintainable {
    private final double volume;
    private final double capacity;
    private int nextRevisionKm = KM_BETWEEN_MAINTENANCES;

    public Utility(final String licensePlate, final String brand, final String model, final double dailyRate, final double volume, final double capacity) {
        super(licensePlate, brand, model, dailyRate);
        System.out.println("Constructeur d'initialisation appelé - UTILITY");

        this.volume = volume;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" %.1f m3 et %.0f kg de capacité", this.volume, this.capacity);
    }

    @Override
    public double rentalRate(int days) {
        return days * dailyRate + 20;
    }

    @Override
    public String getCategory() {
        return "UTILITY";
    }

    public boolean canTransport(double mass) {
        return mass <= this.capacity;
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
