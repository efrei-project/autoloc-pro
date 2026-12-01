package app.commands;

import app.options.IntOption;
import app.options.StringOption;
import clients.Client;
import rental.RentalAgency;
import vehicles.Vehicle;

public class RentVehicleCommand extends Command {

    @Override
    protected void execute(RentalAgency agency) {
        agency.displayClients();
        Client client = agency.findClientByPermit(ask(new StringOption("Numéro de permis du client")));
        if (client == null) {
            System.out.println("Location refusée : client introuvable.");
            return;
        }

        agency.displayAvailableVehicles();
        Vehicle vehicle = agency.findVehicleByLicensePlate(ask(new StringOption("Immatriculation du véhicule")));
        if (vehicle == null) {
            System.out.println("Location refusée : véhicule introuvable.");
            return;
        }
        if (!vehicle.isAvailableForReservation()) {
            System.out.println("Location refusée : le véhicule " + vehicle.getLicensePlate() + " n'est pas disponible (" + vehicle.getCondition() + ").");
            return;
        }

        int startDate = ask(new IntOption("Jour de début", RentalAgency.MIN_DAY, RentalAgency.MAX_DAY));
        int duration = ask(new IntOption("Durée (jours)", 1, RentalAgency.MAX_DAY));
        agency.rentVehicle(client, vehicle, startDate, duration);
    }
}
