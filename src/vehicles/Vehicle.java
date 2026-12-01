package vehicles;

import clients.Client;
import constants.GlobalConstants;
import interfaces.Insurable;
import interfaces.Reservable;

import java.util.Objects;

public abstract class Vehicle implements Insurable, Reservable {
    private static int vehicleCount = 0;

    protected final String licensePlate;
    protected String brand;
    protected String model;
    protected int mileage;
    protected double dailyRate;
    protected VehiculeCondition condition;
    private double deductible;
    private boolean insured;

    public Vehicle() {
        System.out.println("Constructeur par défaut appelé - VEHICLE");
        this.licensePlate = "N/A";
        this.brand = "N/A";
        this.model = "N/A";
        this.mileage = 0;
        this.dailyRate = 0.0;
        this.condition = VehiculeCondition.AVAILABLE;
        vehicleCount++;
    }

    public Vehicle(final String licensePlate, final String brand, final String model, final double dailyRate) {
        System.out.println("Constructeur d'initialisation appelé - VEHICLE");
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.model = model;
        this.mileage = 0;
        this.dailyRate = isValidDailyRate(dailyRate) ? dailyRate : 0.0;
        this.condition = VehiculeCondition.AVAILABLE;
        vehicleCount++;
    }

    protected Vehicle(final Vehicle v) {
        this(Objects.requireNonNull(v, "Le véhicule à copier ne peut pas être null").licensePlate,
                v.brand, v.model, v.dailyRate);
        System.out.println("Constructeur de copie appelé - VEHICLE");
        this.mileage = v.mileage;
        this.condition = v.condition;
        this.deductible = v.deductible;
        this.insured = v.insured;
    }

    public void drive(int km) {
        if (km < 0) {
            System.out.println("Erreur : la distance parcourue ne peut pas être négative.");
            return;
        }
        this.mileage += km;
    }

    public void displayInfo() {
        System.out.println("Vehicule{" +
                "immatriculation='" + licensePlate + '\'' +
                ", marque='" + brand + '\'' +
                ", modele='" + model + '\'' +
                ", km=" + mileage +
                ", tarif=" + dailyRate +
                ", disponible=" + isAvailable() +
                '}');
    }

    public static int getVehicleCount() {
        return vehicleCount;
    }

    private static boolean isValidDailyRate(double dailyRate) {
        if (dailyRate < 0) {
            System.out.println("Erreur : le tarif journalier ne peut pas être négatif (valeur ignorée).");
            return false;
        }
        return true;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        if (mileage < 0) {
            System.out.println("Erreur : le kilométrage ne peut pas être négatif (valeur ignorée).");
            return;
        }
        this.mileage = mileage;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        if (isValidDailyRate(dailyRate)) {
            this.dailyRate = dailyRate;
        }
    }

    public boolean isAvailable() {
        return condition == VehiculeCondition.AVAILABLE;
    }

    public VehiculeCondition getCondition() {
        return condition;
    }

    public void setCondition(VehiculeCondition condition) {
        this.condition = condition;
    }

    public double getDeductible() {
        return deductible;
    }

    @Override
    public double calculateInsurancePremium() {
        return BASE_INSURANCE_RATE * dailyRate;
    }

    @Override
    public boolean isInsured() {
        return insured;
    }

    @Override
    public void subscribeInsurance(double deductibleAmount) {
        if (deductibleAmount < 0) {
            System.out.println("Erreur : la franchise ne peut pas être négative (valeur ignorée).");
            return;
        }
        this.deductible = deductibleAmount;
        this.insured = true;
        log("ASSURANCE SOUSCRITE (franchise " + deductibleAmount + " " + GlobalConstants.DEVISE + ")");
    }

    @Override
    public boolean isAvailableForReservation() {
        return condition == VehiculeCondition.AVAILABLE;
    }

    @Override
    public void reserve(Client client, int durationDays) {
        if (client == null || durationDays <= 0) {
            System.out.println("Erreur : client absent ou durée invalide, réservation refusée.");
            return;
        }
        if (!isAvailableForReservation()) {
            System.out.println("Erreur : le véhicule " + licensePlate + " n'est pas disponible (" + condition + ").");
            return;
        }
        this.condition = VehiculeCondition.RENTED;
        log("RÉSERVÉ par " + client.getFullName() + " " + client.getName() + " pour " + durationDays + " jour(s)");
    }

    @Override
    public void releaseReservation() {
        this.condition = VehiculeCondition.AVAILABLE;
        log("RÉSERVATION LIBÉRÉE");
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                licensePlate,
                brand,
                model,
                mileage,
                dailyRate,
                GlobalConstants.DEVISE,
                condition
        );
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicle other = (Vehicle) obj;

        return Objects.equals(this.licensePlate, other.licensePlate);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(licensePlate);
    }

    public abstract double rentalRate(int days);
    public abstract String getCategory();

    protected void log(String action) {
        System.out.println("[LOG] " + this.getCategory() + " " + this.licensePlate + " : " + action);
    }
}
