package test;

import clients.Client;
import clients.Company;
import clients.Particular;
import rental.RentalAgency;
import rental.RentalContract;
import vehicles.Bike;
import vehicles.Car;
import vehicles.LuxeCar;
import vehicles.Utility;

public class TestAgency {

    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency();

        System.out.println("=== Ajout des véhicules ===");
        Car clio = new Car("AA-111-BB", "Renault", "Clio", 35.0, 5, "Essence", false);
        Bike mt07 = new Bike("AA-222-BB", "Yamaha", "MT-07", 30.0, 689);
        Utility master = new Utility("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200);
        LuxeCar classeS = new LuxeCar("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                true, new String[]{"WiFi", "Bar"});
        Car golf = new Car("AA-555-BB", "Volkswagen", "Golf", 40.0, 5, "Diesel", true);
        golf.drive(15000);
        agency.addVehicle(clio);
        agency.addVehicle(mt07);
        agency.addVehicle(master);
        agency.addVehicle(classeS);
        agency.addVehicle(golf);
        agency.addVehicle(new Car("aa-111-bb", "Peugeot", "208", 30.0, 5, "Essence", false));
        agency.addVehicle(null);

        System.out.println();
        System.out.println("=== Ajout des clients ===");
        Client marie = new Particular("Dupont", "Marie", "PERM-001", "0611111111", 1995, true);
        Client durand = new Company("Durand", "Luc", "PERM-002", "0622222222", 1979, "Durand Transports SAS", "12345678900012");
        agency.addClient(marie);
        agency.addClient(durand);
        agency.addClient(new Client("Doublon", "Jean", "perm-001", "0600000000", 2000));
        agency.addClient(new Client("Petit", "Léa", "PERM-003", "0633333333", 2001));
        agency.addClient(new Client("Plein", "Max", "PERM-004", "0644444444", 1990));

        System.out.println();
        agency.displayFleet();
        System.out.println();
        agency.displayClients();

        System.out.println();
        System.out.println("=== Recherches ===");
        System.out.println("Recherche aa-333-bb : " + agency.findVehicleByLicensePlate("aa-333-bb"));
        System.out.println("Recherche ZZ-999-ZZ : " + agency.findVehicleByLicensePlate("ZZ-999-ZZ"));
        System.out.println("Recherche PERM-002  : " + agency.findClientByPermit("PERM-002"));
        System.out.println("Recherche PERM-999  : " + agency.findClientByPermit("PERM-999"));

        System.out.println();
        System.out.println("=== Locations ===");
        RentalContract c1 = agency.rentVehicle(marie, clio, 10, 7);
        RentalContract c2 = agency.rentVehicle(durand, classeS, 12, 3);
        System.out.println("Relouer la Clio (déjà louée) :");
        RentalContract refused = agency.rentVehicle(durand, clio, 15, 2);
        System.out.println("Contrat retourné : " + refused);
        System.out.println("Client inconnu :");
        agency.rentVehicle(new Client("Inconnu", "Bob", "PERM-999", "0", 1990), mt07, 1, 2);
        System.out.println("Date invalide :");
        agency.rentVehicle(marie, mt07, 400, 2);
        System.out.println("Durée invalide :");
        agency.rentVehicle(marie, mt07, 20, 0);

        System.out.println();
        System.out.printf("Montant contrat Clio (7 j, -10%% durée, -5%% particulier) : %.2f EUR%n", c1.calculateTotalAmount());
        System.out.printf("Montant contrat Classe S (3 j, chauffeur, -10%% entreprise) : %.2f EUR%n", c2.calculateTotalAmount());

        System.out.println();
        System.out.println("=== Disponibilité (polymorphisme) ===");
        agency.displayAvailableVehicles();

        System.out.println();
        agency.displayStatistics();

        System.out.println();
        System.out.println("=== Entretien ===");
        agency.displayVehiclesNeedingMaintenance();
        System.out.println("Entretien d'un véhicule loué :");
        clio.drive(11000);
        agency.performMaintenance("AA-111-BB");
        System.out.println("Entretien d'une moto à 0 km (rien à faire mais autorisé) :");
        agency.performMaintenance("AA-222-BB");
        System.out.println("Entretien de la Golf :");
        agency.performMaintenance("AA-555-BB");
        agency.displayVehiclesNeedingMaintenance();

        System.out.println();
        System.out.println("=== Retours ===");
        agency.returnVehicle("AA-111-BB");
        agency.returnVehicle("AA-111-BB");
        agency.returnVehicle("ZZ-999-ZZ");
        System.out.println("État de la Clio : " + clio.getCondition());

        System.out.println();
        System.out.println("=== Nouvelle location de la Clio après retour ===");
        agency.rentVehicle(durand, clio, 30, 2);
        agency.returnVehicle("AA-111-BB");

        System.out.println();
        agency.displayStatistics();

        System.out.println();
        agency.countVehiclesByCategory();

        System.out.println();
        agency.displayCatalogByCategory();

        System.out.println();
        agency.displayClientHistory("PERM-001");
        agency.displayClientHistory("PERM-002");
        agency.displayClientHistory("PERM-003");
        agency.displayClientHistory("PERM-999");
    }
}
