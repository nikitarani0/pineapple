package org;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {

    static int autoId = 101;
    static final String FILE = "bookings.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingServiceImplementation service = new BookingServiceImplementation();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        // Load saved data
        service.loadFromFile(FILE);

        // adjust autoId
        for (Booking b : service.getBookings()) {
            if (b.getBookingID() >= autoId)
                autoId = b.getBookingID() + 1;
        }

        while (true) {

            System.out.println("\n------ VEHICLE SERVICE BOOKING ------");
            System.out.println("1. Add Booking");
            System.out.println("2. Display All Bookings");
            System.out.println("3. Remove Booking");
            System.out.println("4. Summary");
            System.out.println("5. Save & Exit");
            System.out.print("Enter choice: ");

            int ch = Integer.parseInt(sc.nextLine());

            try {
                switch (ch) {

                    case 1:
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Vehicle Number: ");
                        String vehicle = sc.nextLine();

                        System.out.print("Service Type (REGULAR/REPAIR/CLEANING): ");
                        ServiceType type = ServiceType.valueOf(sc.nextLine().toUpperCase());

                        System.out.print("Service Date (dd-MM-yyyy): ");
                        Date date = sdf.parse(sc.nextLine());

                        Booking b = new GarageBooking(autoId++, name, vehicle, type, date);
                        service.addBooking(b);
                        break;

                    case 2:
                        service.listBookings();
                        break;

                    case 3:
                        System.out.print("Enter Booking ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        service.removeBooking(id);
                        break;

                    case 4:
                        service.displayBookingSummary();
                        break;

                    case 5:
                        service.saveToFile(FILE);
                        System.out.println("Exiting...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
