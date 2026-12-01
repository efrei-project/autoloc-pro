package app.commands;

import app.options.BooleanOption;
import app.options.DoubleOption;
import app.options.IntOption;
import app.options.StringOption;
import rental.RentalAgency;
import vehicles.Bike;
import vehicles.Car;
import vehicles.LuxeCar;
import vehicles.Utility;
import vehicles.Vehicle;

public class AddVehicleCommand extends Command {

    @Override
    protected void execute(RentalAgency agency) {
        System.out.println("Type de véhicule : 1. Voiture  2. Moto  3. Utilitaire  4. Voiture de luxe");
        int type = ask(new IntOption("Votre choix", 1, 4));

        String licensePlate = ask(new StringOption("Immatriculation")).toUpperCase();
        if (agency.findVehicleByLicensePlate(licensePlate) != null) {
            System.out.println("Erreur : un véhicule immatriculé " + licensePlate + " existe déjà.");
            return;
        }
        String brand = ask(new StringOption("Marque"));
        String model = ask(new StringOption("Modèle"));
        double dailyRate = ask(new DoubleOption("Tarif journalier (EUR)", 0));
        int mileage = ask(new IntOption("Kilométrage actuel", 0, Integer.MAX_VALUE));

        Vehicle vehicle;
        switch (type) {
            case 1 -> vehicle = askCar(licensePlate, brand, model, dailyRate);
            case 2 -> vehicle = new Bike(licensePlate, brand, model, dailyRate,
                    ask(new IntOption("Cylindrée (cm3)", 1, 5000)));
            case 3 -> vehicle = new Utility(licensePlate, brand, model, dailyRate,
                    ask(new DoubleOption("Volume de chargement (m3)", 0)),
                    ask(new DoubleOption("Capacité de charge (kg)", 0)));
            default -> vehicle = askLuxeCar(licensePlate, brand, model, dailyRate);
        }
        vehicle.setMileage(mileage);
        agency.addVehicle(vehicle);
    }

    private Car askCar(String licensePlate, String brand, String model, double dailyRate) {
        int places = ask(new IntOption("Nombre de places", 1, 9));
        String fuelType = ask(new StringOption("Type de carburant"));
        boolean automatic = ask(new BooleanOption("Boîte automatique"));
        return new Car(licensePlate, brand, model, dailyRate, places, fuelType, automatic);
    }

    private LuxeCar askLuxeCar(String licensePlate, String brand, String model, double dailyRate) {
        int places = ask(new IntOption("Nombre de places", 1, 9));
        String fuelType = ask(new StringOption("Type de carburant"));
        boolean automatic = ask(new BooleanOption("Boîte automatique"));
        boolean driver = ask(new BooleanOption("Chauffeur inclus"));
        String rawOptions = ask(new StringOption("Options (séparées par des virgules, vide si aucune)", true));
        String[] options = rawOptions.isEmpty() ? new String[0] : rawOptions.split("\\s*,\\s*");
        return new LuxeCar(licensePlate, brand, model, dailyRate, places, fuelType, automatic, driver, options);
    }
}
