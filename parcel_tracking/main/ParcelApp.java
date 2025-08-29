package parcel_tracking.main;

import parcel_tracking.models.Parcel;
import parcel_tracking.services.ParcelService;
import parcel_tracking.services.TrackingService;
import parcel_tracking.exceptions.InvalidParcelStatusException;

import java.time.LocalDate;
import java.util.Scanner;

public class ParcelApp {
    private static ParcelService parcelService = new ParcelService();
    private static TrackingService trackingService = new TrackingService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Parcel Delivery Tracker ---");
            System.out.println("1. Add Parcel");
            System.out.println("2. Update Parcel Status");
            System.out.println("3. View Parcel Details");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (option) {
                    case 1 -> addParcel();
                    case 2 -> updateStatus();
                    case 3 -> viewDetails();
                    case 4 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addParcel() {
        System.out.print("Enter Parcel ID: ");
        String parcelId = scanner.nextLine();
        System.out.print("Sender Name: ");
        String sender = scanner.nextLine();
        System.out.print("Receiver Name: ");
        String receiver = scanner.nextLine();
        System.out.print("Weight (kg): ");
        double weight = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Initial Status: ");
        String status = scanner.nextLine();
        System.out.print("Expected Delivery Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        parcelService.addParcel(parcelId, sender, receiver, weight, status, date);
        System.out.println("Parcel added.");
    }

    private static void updateStatus() throws InvalidParcelStatusException {
        System.out.print("Enter Parcel ID: ");
        String id = scanner.nextLine();
        if (!parcelService.exists(id)) {
            System.out.println("Parcel not found.");
            return;
        }
        System.out.print("New Status (In Transit / Delivered / Cancelled): ");
        String status = scanner.nextLine();
        trackingService.updateStatus(parcelService.getParcel(id), status);
        System.out.println("Status updated successfully.");
    }

    private static void viewDetails() {
        System.out.print("Enter Parcel ID: ");
        String id = scanner.nextLine();
        Parcel parcel = parcelService.getParcel(id);
        if (parcel == null) {
            System.out.println("Parcel not found.");
            return;
        }
        System.out.println("Parcel ID: " + parcel.getParcelId());
        System.out.println("Sender: " + parcel.getSender().getName());
        System.out.println("Receiver: " + parcel.getReceiver().getName());
        System.out.println("Weight: " + parcel.getWeight() + " kg");
        System.out.println("Status: " + parcel.getStatus());
        System.out.println("Expected Delivery Date: " + parcel.getDeliveryDate());
        System.out.println("Status Log:");
        parcel.getStatusLog().forEach(System.out::println);
    }
}
