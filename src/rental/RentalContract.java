package rental;

import clients.Client;
import constants.GlobalConstants;
import vehicles.Vehicle;

import java.util.Objects;

public class RentalContract {
    private final Client client;
    private final Vehicle vehicle;
    private final int startDate;
    private final int durationDays;
    private boolean closed;

    public RentalContract(final Client client, final Vehicle vehicle, final int startDate, final int durationDays) {
        this.client = Objects.requireNonNull(client, "Le client ne peut pas être null");
        this.vehicle = Objects.requireNonNull(vehicle, "Le véhicule ne peut pas être null");
        this.startDate = startDate;
        this.durationDays = durationDays;
        this.closed = false;

        vehicle.reserve(client, durationDays);
    }

    public double calculateTotalAmount() {
        return vehicle.rentalRate(durationDays) * (1 - client.calculateDiscount());
    }

    public void close() {
        if (closed) {
            System.out.println("Erreur : ce contrat est déjà clôturé.");
            return;
        }
        closed = true;
        vehicle.releaseReservation();
    }

    public Client getClient() {
        return client;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getStartDate() {
        return startDate;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public int getEndDate() {
        return startDate + durationDays - 1;
    }

    public boolean isClosed() {
        return closed;
    }

    @Override
    public String toString() {
        return String.format("Contrat [%s] %s %s -> %s %s - jours %d à %d (%d j) - %.2f %s - %s",
                vehicle.getLicensePlate(),
                vehicle.getBrand(),
                vehicle.getModel(),
                client.getFullName(),
                client.getName(),
                startDate,
                getEndDate(),
                durationDays,
                calculateTotalAmount(),
                GlobalConstants.DEVISE,
                closed ? "CLÔTURÉ" : "EN COURS");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RentalContract other = (RentalContract) obj;

        return startDate == other.startDate
                && Objects.equals(client, other.client)
                && Objects.equals(vehicle, other.vehicle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(client, vehicle, startDate);
    }
}
