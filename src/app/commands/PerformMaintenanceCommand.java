package app.commands;

import app.options.StringOption;
import rental.RentalAgency;

public class PerformMaintenanceCommand extends Command {

    @Override
    protected void execute(RentalAgency agency) {
        agency.displayVehiclesNeedingMaintenance();
        agency.performMaintenance(ask(new StringOption("Immatriculation du véhicule à entretenir")));
    }
}
