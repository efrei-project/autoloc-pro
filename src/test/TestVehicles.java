package test;

import clients.Client;
import interfaces.Maintainable;
import vehicles.Bike;
import vehicles.Car;
import vehicles.LuxeCar;
import vehicles.Utility;
import vehicles.Vehicle;

import java.util.Scanner;

public class TestVehicles {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Test constructeur par défaut ===");
        Vehicle defaultVehicle = new Car();
        defaultVehicle.displayInfo();

        System.out.println();
        System.out.println("=== Test constructeur d'initialisation ===");
        System.out.print("Marque : ");
        String brand = scanner.nextLine();
        System.out.print("Modèle : ");
        String model = scanner.nextLine();
        Car vehicle = new Car("AB-123-CD", brand, model, 35.0, 5, "Essence", false);
        vehicle.displayInfo();

        System.out.println();
        System.out.println("=== Test trajet de 250 km ===");
        System.out.print("Avant 250 km : ");
        vehicle.displayInfo();
        vehicle.drive(250);
        System.out.print("Après 250 km : ");
        vehicle.displayInfo();

        System.out.println();
        System.out.println("=== Test constructeur de copie ===");
        Car copy = new Car(vehicle);
        copy.displayInfo();

        System.out.println();
        System.out.println("=== Test toString() ===");
        System.out.println(vehicle);

        System.out.println();
        System.out.println("=== Test validations des setters ===");
        vehicle.setDailyRate(-10.0);
        vehicle.setMileage(-500);
        System.out.println("Après valeurs négatives (inchangé) : " + vehicle);
        vehicle.setDailyRate(40.0);
        System.out.println("Après tarif = 40.0 : " + vehicle);

        System.out.println();
        System.out.println("=== Test == / equals() / hashCode() ===");
        Car v1 = new Car("XY-999-ZZ", "Peugeot", "208", 30.0, 5, "Essence", false);
        Car v2 = new Car("XY-999-ZZ", "Citroën", "C3", 32.0, 5, "Diesel", true);
        Car v3 = new Car("ZZ-000-AA", "Peugeot", "208", 30.0, 5, "Essence", false);
        System.out.println("v1 == v2        : " + (v1 == v2));
        System.out.println("v1.equals(v2)   : " + v1.equals(v2));
        System.out.println("hashCode égaux  : " + (v1.hashCode() == v2.hashCode()));
        System.out.println("v1.equals(v3)   : " + v1.equals(v3));

        System.out.println();
        System.out.println("=== Flotte polymorphe (for-each) ===");
        Vehicle[] fleet = {
                new Car("AA-111-BB", "Renault", "Clio", 35.0, 5, "Essence", false),
                new Bike("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utility("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new LuxeCar("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                        true, new String[]{"WiFi", "Bar"})
        };
        for (Vehicle v : fleet) {
            System.out.println(v);
        }

        System.out.println();
        System.out.println("=== Tarifs de location (3 jours / 7 jours) ===");
        for (Vehicle v : fleet) {
            System.out.printf("%-9s %s : 3 j = %.2f EUR, 7 j = %.2f EUR%n",
                    v.getCategory(), v.getLicensePlate(), v.rentalRate(3), v.rentalRate(7));
        }

        System.out.println();
        System.out.println("=== Assurance ===");
        Vehicle insured = fleet[0];
        System.out.println("Assuré avant souscription : " + insured.isInsured());
        System.out.printf("Prime journalière : %.2f EUR%n", insured.calculateInsurancePremium());
        insured.subscribeInsurance(500.0);
        System.out.println("Assuré après souscription : " + insured.isInsured() + " (franchise " + insured.getDeductible() + " EUR)");

        System.out.println();
        System.out.println("=== Réservation ===");
        Client client = new Client("Dupont", "Marie", "PERM-123456", "0612345678", 1995);
        Vehicle reserved = fleet[1];
        System.out.println("Disponible pour réservation : " + reserved.isAvailableForReservation());
        reserved.reserve(client, 3);
        System.out.println(reserved);
        System.out.println("Disponible pour réservation : " + reserved.isAvailableForReservation());
        reserved.reserve(client, 2);
        reserved.releaseReservation();
        System.out.println(reserved);

        System.out.println();
        System.out.println("=== Véhicules Maintainable nécessitant un entretien ===");
        fleet[0].drive(12000);
        fleet[2].drive(9500);
        printVehiclesNeedingMaintenance(fleet);

        System.out.println();
        System.out.println("=== Entretien des véhicules concernés ===");
        for (Vehicle v : fleet) {
            if (v instanceof Maintainable) {
                Maintainable m = (Maintainable) v;
                if (m.needsMaintenance()) {
                    m.performMaintenance();
                    System.out.println(v);
                }
            }
        }

        System.out.println();
        System.out.println("=== Après entretien ===");
        printVehiclesNeedingMaintenance(fleet);

        System.out.println();
        System.out.println("=== Compteur ===");
        System.out.println("Nombre de véhicules créés : " + Vehicle.getVehicleCount());

        scanner.close();
    }

    private static void printVehiclesNeedingMaintenance(Vehicle[] fleet) {
        boolean found = false;
        for (Vehicle v : fleet) {
            if (v instanceof Maintainable) {
                Maintainable m = (Maintainable) v;
                if (m.needsMaintenance()) {
                    System.out.println("À entretenir : " + v);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Aucun véhicule à entretenir.");
        }
    }
}
