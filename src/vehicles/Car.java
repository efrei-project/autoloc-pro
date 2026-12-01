package vehicles;

import interfaces.Maintainable;

public class Car extends Vehicle implements Maintainable {
    private int places;
    private String fuelType;
    private boolean automatic;
    private int nextRevisionKm = KM_BETWEEN_MAINTENANCES;

    public Car() {
        super();
        System.out.println("Constructeur par défaut appelé - CAR");

        this.places = 5;
        this.fuelType = "N/A";
        this.automatic = false;
    }

    public Car(final String licensePlate, final String brand, final String model, final double dailyRate, final int places, final String fuelType, final boolean automatic) {
        super(licensePlate, brand, model, dailyRate);
        System.out.println("Constructeur d'initialisation appelé - CAR");

        this.places = places;
        this.fuelType = fuelType;
        this.automatic = automatic;
    }

    public Car(final Car c) {
        super(c);
        System.out.println("Constructeur de copie appelé - CAR");

        this.places = c.places;
        this.fuelType = c.fuelType;
        this.automatic = c.automatic;
        this.nextRevisionKm = c.nextRevisionKm;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" %d places, %s type de carburant, %s", this.places, this.fuelType, this.automatic ? "Automatique" : "Manuelle");
    }

    @Override
    public double rentalRate(int days) {
        double discount = 0.0;

        if (days >= 7) discount = 0.1;
        return days * dailyRate * (1.0 - discount);
    }

    @Override
    public String getCategory() {
        return "CAR";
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
