package app.commands;

import app.options.StringOption;
import rental.RentalAgency;

public class ReturnVehicleCommand extends Command {

    @Override
    protected void execute(RentalAgency agency) {
        agency.returnVehicle(ask(new StringOption("Immatriculation du véhicule à retourner")));
    }
}
