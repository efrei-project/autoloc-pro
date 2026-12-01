package app;

import app.commands.AddClientCommand;
import app.commands.AddVehicleCommand;
import app.commands.ClientHistoryCommand;
import app.commands.PerformMaintenanceCommand;
import app.commands.RentVehicleCommand;
import app.commands.ReturnVehicleCommand;
import clients.Company;
import clients.Particular;
import rental.RentalAgency;
import vehicles.Bike;
import vehicles.Car;
import vehicles.LuxeCar;
import vehicles.Utility;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class MenuPrincipal {
    private static final int QUIT = 0;
    private static final int MAX_CHOICE = 11;

    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency();
        loadDemoData(agency);

        try (Scanner scanner = new Scanner(System.in)) {
            int choice = QUIT;
            do {
                displayMenu();
                choice = readChoice(scanner);
                switch (choice) {
                    case 1 -> new AddVehicleCommand().run(scanner, agency);
                    case 2 -> new AddClientCommand().run(scanner, agency);
                    case 3 -> new RentVehicleCommand().run(scanner, agency);
                    case 4 -> new ReturnVehicleCommand().run(scanner, agency);
                    case 5 -> agency.displayFleet();
                    case 6 -> agency.displayAvailableVehicles();
                    case 7 -> agency.displayVehiclesNeedingMaintenance();
                    case 8 -> new PerformMaintenanceCommand().run(scanner, agency);
                    case 9 -> {
                        agency.displayStatistics();
                        agency.countVehiclesByCategory();
                    }
                    case 10 -> agency.displayCatalogByCategory();
                    case 11 -> new ClientHistoryCommand().run(scanner, agency);
                    case QUIT -> System.out.println("Au revoir !");
                    default -> System.out.println("Choix inconnu.");
                }
            } while (choice != QUIT);
        } catch (NoSuchElementException e) {
            System.out.println();
            System.out.println("Fin de la saisie, fermeture de l'application.");
        }
    }

    private static void displayMenu() {
        System.out.println();
        System.out.println("========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("11. Afficher l'historique d'un client");
        System.out.println("0. Quitter");
    }

    private static int readChoice(Scanner scanner) {
        while (true) {
            System.out.print("Votre choix : ");
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice >= QUIT && choice <= MAX_CHOICE) {
                    return choice;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Saisie invalide : entrez un nombre entre " + QUIT + " et " + MAX_CHOICE + ".");
        }
    }

    private static void loadDemoData(RentalAgency agency) {
        System.out.println("=== Chargement du jeu de données de démonstration ===");
        agency.addClient(new Particular("Dupont", "Marie", "PERM-001", "0611111111", 1995, true));
        agency.addClient(new Company("Durand", "Luc", "PERM-002", "0622222222", 1979, "Durand Transports SAS", "12345678900012"));

        agency.addVehicle(new Car("AA-111-BB", "Renault", "Clio", 35.0, 5, "Essence", false));
        agency.addVehicle(new Bike("AA-222-BB", "Yamaha", "MT-07", 30.0, 689));
        agency.addVehicle(new Utility("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200));
        agency.addVehicle(new LuxeCar("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                true, new String[]{"WiFi", "Bar"}));
        Car golf = new Car("AA-555-BB", "Volkswagen", "Golf", 40.0, 5, "Diesel", true);
        golf.drive(15000);
        agency.addVehicle(golf);

        System.out.println();
        agency.displayClients();
        System.out.println();
        agency.displayFleet();
    }
}
