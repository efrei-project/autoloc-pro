package rental;

import clients.Client;
import constants.GlobalConstants;
import interfaces.Maintainable;
import vehicles.Bike;
import vehicles.Car;
import vehicles.LuxeCar;
import vehicles.Utility;
import vehicles.Vehicle;
import vehicles.VehiculeCondition;

import java.util.ArrayList;

public class RentalAgency {
    public static final int MIN_DAY = 1;
    public static final int MAX_DAY = 365;

    private final ArrayList<Vehicle> fleet;
    private final ArrayList<Client> clients;
    private final ArrayList<RentalContract> contracts;

    public RentalAgency() {
        this.fleet = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.contracts = new ArrayList<>();
    }

    public boolean addVehicle(Vehicle v) {
        if (v == null) {
            System.out.println("Erreur : véhicule invalide.");
            return false;
        }
        if (findVehicleByLicensePlate(v.getLicensePlate()) != null) {
            System.out.println("Erreur : un véhicule immatriculé " + v.getLicensePlate() + " existe déjà.");
            return false;
        }
        fleet.add(v);
        System.out.println("Véhicule ajouté : " + v.getLicensePlate());
        return true;
    }

    public boolean addClient(Client c) {
        if (c == null) {
            System.out.println("Erreur : client invalide.");
            return false;
        }
        if (findClientByPermit(c.getPermitNumber()) != null) {
            System.out.println("Erreur : un client avec le permis " + c.getPermitNumber() + " existe déjà.");
            return false;
        }
        clients.add(c);
        System.out.println("Client ajouté : " + c.getFullName() + " " + c.getName());
        return true;
    }

    public Vehicle findVehicleByLicensePlate(String licensePlate) {
        if (licensePlate == null) return null;
        for (Vehicle vehicle : fleet) {
            if (vehicle.getLicensePlate().equalsIgnoreCase(licensePlate.trim())) {
                return vehicle;
            }
        }
        return null;
    }

    public Client findClientByPermit(String permitNumber) {
        if (permitNumber == null) return null;
        for (Client client : clients) {
            if (client.getPermitNumber().equalsIgnoreCase(permitNumber.trim())) {
                return client;
            }
        }
        return null;
    }

    public RentalContract rentVehicle(Client c, Vehicle v, int startDate, int duration) {
        if (c == null || findClientByPermit(c.getPermitNumber()) == null) {
            System.out.println("Location refusée : client inconnu de l'agence.");
            return null;
        }
        if (v == null || findVehicleByLicensePlate(v.getLicensePlate()) == null) {
            System.out.println("Location refusée : véhicule inconnu de l'agence.");
            return null;
        }
        if (!v.isAvailableForReservation()) {
            System.out.println("Location refusée : le véhicule " + v.getLicensePlate() + " n'est pas disponible (" + v.getCondition() + ").");
            return null;
        }
        if (startDate < MIN_DAY || startDate > MAX_DAY) {
            System.out.println("Location refusée : la date de début doit être comprise entre " + MIN_DAY + " et " + MAX_DAY + ".");
            return null;
        }
        if (duration <= 0) {
            System.out.println("Location refusée : la durée doit être strictement positive.");
            return null;
        }
        RentalContract contract = new RentalContract(c, v, startDate, duration);
        contracts.add(contract);
        System.out.println("Contrat créé : " + contract);
        return contract;
    }

    public boolean returnVehicle(String licensePlate) {
        Vehicle v = findVehicleByLicensePlate(licensePlate);
        if (v == null) {
            System.out.println("Retour refusé : aucun véhicule immatriculé " + licensePlate + ".");
            return false;
        }
        RentalContract contract = findOpenContract(v);
        if (contract == null) {
            System.out.println("Retour refusé : aucun contrat en cours pour " + v.getLicensePlate() + ".");
            return false;
        }
        contract.close();
        System.out.printf("Contrat clôturé : %s - montant %.2f %s%n",
                v.getLicensePlate(), contract.calculateTotalAmount(), GlobalConstants.DEVISE);
        return true;
    }

    public boolean performMaintenance(String licensePlate) {
        Vehicle v = findVehicleByLicensePlate(licensePlate);
        if (v == null) {
            System.out.println("Entretien refusé : aucun véhicule immatriculé " + licensePlate + ".");
            return false;
        }
        if (!(v instanceof Maintainable)) {
            System.out.println("Entretien refusé : le véhicule " + v.getLicensePlate() + " n'est pas maintenable.");
            return false;
        }
        if (!v.isAvailable()) {
            System.out.println("Entretien refusé : le véhicule " + v.getLicensePlate() + " est actuellement " + v.getCondition() + ".");
            return false;
        }
        Maintainable m = (Maintainable) v;
        m.performMaintenance();
        return true;
    }

    public void displayFleet() {
        System.out.println("--- Flotte complète (" + fleet.size() + " véhicule(s)) ---");
        if (fleet.isEmpty()) {
            System.out.println("Aucun véhicule.");
            return;
        }
        for (Vehicle vehicle : fleet) {
            System.out.println(vehicle);
        }
    }

    public void displayClients() {
        System.out.println("--- Clients (" + clients.size() + ") ---");
        if (clients.isEmpty()) {
            System.out.println("Aucun client.");
            return;
        }
        for (Client client : clients) {
            System.out.println(client);
        }
    }

    public void displayAvailableVehicles() {
        System.out.println("--- Véhicules disponibles ---");
        boolean found = false;
        for (Vehicle vehicle : fleet) {
            if (vehicle.isAvailableForReservation()) {
                System.out.println(vehicle);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Aucun véhicule disponible.");
        }
    }

    public void displayVehiclesNeedingMaintenance() {
        System.out.println("--- Véhicules à entretenir ---");
        boolean found = false;
        for (Vehicle vehicle : fleet) {
            if (vehicle instanceof Maintainable) {
                Maintainable m = (Maintainable) vehicle;
                if (m.needsMaintenance()) {
                    System.out.println(vehicle);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Aucun véhicule à entretenir.");
        }
    }

    public void displayCatalogByCategory() {
        System.out.println("--- Catalogue par catégorie ---");
        if (fleet.isEmpty()) {
            System.out.println("Aucun véhicule.");
            return;
        }
        ArrayList<String> categories = new ArrayList<>();
        for (Vehicle vehicle : fleet) {
            if (!categories.contains(vehicle.getCategory())) {
                categories.add(vehicle.getCategory());
            }
        }
        for (String category : categories) {
            System.out.println("[" + category + "]");
            for (Vehicle vehicle : fleet) {
                if (vehicle.getCategory().equals(category)) {
                    System.out.println("  " + vehicle);
                }
            }
        }
    }

    public void countVehiclesByCategory() {
        int cars = 0;
        int luxeCars = 0;
        int bikes = 0;
        int utilities = 0;
        for (Vehicle v : fleet) {
            if (v instanceof LuxeCar) {
                luxeCars++;
            } else if (v instanceof Car) {
                cars++;
            } else if (v instanceof Bike) {
                bikes++;
            } else if (v instanceof Utility) {
                utilities++;
            }
        }
        System.out.println("--- Nombre de véhicules par catégorie ---");
        System.out.println("Voitures       : " + cars);
        System.out.println("Voitures luxe  : " + luxeCars);
        System.out.println("Motos          : " + bikes);
        System.out.println("Utilitaires    : " + utilities);
    }

    public void displayStatistics() {
        double revenue = 0.0;
        int closedContracts = 0;
        for (RentalContract contract : contracts) {
            if (contract.isClosed()) {
                revenue += contract.calculateTotalAmount();
                closedContracts++;
            }
        }

        int rented = 0;
        int needingMaintenance = 0;
        for (Vehicle vehicle : fleet) {
            if (vehicle.getCondition() == VehiculeCondition.RENTED) {
                rented++;
            }
            if (vehicle instanceof Maintainable) {
                Maintainable m = (Maintainable) vehicle;
                if (m.needsMaintenance()) {
                    needingMaintenance++;
                }
            }
        }
        double occupancyRate = fleet.isEmpty() ? 0.0 : (double) rented / fleet.size() * 100;

        System.out.println("--- Statistiques de l'agence ---");
        System.out.println("Véhicules          : " + fleet.size());
        System.out.println("Clients            : " + clients.size());
        System.out.println("Contrats           : " + contracts.size() + " (" + closedContracts + " clôturé(s), " + (contracts.size() - closedContracts) + " en cours)");
        System.out.printf("Chiffre d'affaires : %.2f %s%n", revenue, GlobalConstants.DEVISE);
        System.out.printf("Taux d'occupation  : %.1f %% (%d/%d loué(s))%n", occupancyRate, rented, fleet.size());
        System.out.println("À réviser          : " + needingMaintenance);
    }

    public void displayClientHistory(String permitNumber) {
        Client c = findClientByPermit(permitNumber);
        if (c == null) {
            System.out.println("Aucun client avec le permis " + permitNumber + ".");
            return;
        }
        System.out.println("--- Historique de " + c.getFullName() + " " + c.getName() + " ---");
        boolean found = false;
        for (RentalContract contract : contracts) {
            if (contract.getClient().equals(c)) {
                System.out.println(contract);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Aucune location.");
        }
    }

    public int getVehicleCount() {
        return fleet.size();
    }

    public int getClientCount() {
        return clients.size();
    }

    public int getContractCount() {
        return contracts.size();
    }

    private RentalContract findOpenContract(Vehicle v) {
        for (RentalContract contract : contracts) {
            if (!contract.isClosed() && contract.getVehicle().equals(v)) {
                return contract;
            }
        }
        return null;
    }
}
