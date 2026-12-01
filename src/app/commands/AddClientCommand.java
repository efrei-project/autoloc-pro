package app.commands;

import app.options.BooleanOption;
import app.options.IntOption;
import app.options.StringOption;
import clients.Client;
import clients.Company;
import clients.Particular;
import rental.RentalAgency;

import java.time.Year;

public class AddClientCommand extends Command {

    @Override
    protected void execute(RentalAgency agency) {
        System.out.println("Type de client : 1. Particulier  2. Entreprise");
        int type = ask(new IntOption("Votre choix", 1, 2));

        String permitNumber = ask(new StringOption("Numéro de permis")).toUpperCase();
        if (agency.findClientByPermit(permitNumber) != null) {
            System.out.println("Erreur : un client avec le permis " + permitNumber + " existe déjà.");
            return;
        }
        String name = ask(new StringOption("Nom"));
        String firstName = ask(new StringOption("Prénom"));
        String phone = ask(new StringOption("Téléphone"));
        int birthYear = ask(new IntOption("Année de naissance", 1900, Year.now().getValue() - 18));

        Client client;
        if (type == 1) {
            boolean insuredOverOneYear = ask(new BooleanOption("Assuré depuis plus d'un an"));
            client = new Particular(name, firstName, permitNumber, phone, birthYear, insuredOverOneYear);
        } else {
            String socialReason = ask(new StringOption("Raison sociale"));
            String siret = ask(new StringOption("SIRET"));
            client = new Company(name, firstName, permitNumber, phone, birthYear, socialReason, siret);
        }
        agency.addClient(client);
    }
}
