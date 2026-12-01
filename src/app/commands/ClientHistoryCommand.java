package app.commands;

import app.options.StringOption;
import rental.RentalAgency;

public class ClientHistoryCommand extends Command {

    @Override
    protected void execute(RentalAgency agency) {
        agency.displayClients();
        agency.displayClientHistory(ask(new StringOption("Numéro de permis du client")));
    }
}
