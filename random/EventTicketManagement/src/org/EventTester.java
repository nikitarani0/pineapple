package org;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


public class EventTester {

    private static final String CSV_FILE = "tickets.csv";
    private static final String BIN_FILE = "tickets.ser";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Map<Integer, EventTicket> tickets = null;

        // 1) Try to load serialized data, otherwise use hardcoded sample data
        try {
            tickets = IOUtils.deserialize(BIN_FILE);
            if (tickets == null || tickets.isEmpty()) {
                tickets = CollectionUtils.populateEvents();
                System.out.println("Loaded sample data (no binary file found or empty).");
            } else {
                System.out.println("Loaded tickets from serialized file.");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load binary data: " + e.getMessage());
            tickets = CollectionUtils.populateEvents();
            System.out.println("Falling back to sample data.");
        }

        // Optionally keep CSV in sync at start (not required)
        try {
            IOUtils.saveToCSV(tickets, CSV_FILE);
        } catch (IOException e) {
            System.out.println("Warning: couldn't create CSV at startup: " + e.getMessage());
        }

        // 2) Menu loop
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            String input = sc.nextLine();
            int choice = -1;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException nfe) {
                System.out.println("Invalid choice; enter a number.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        displayAll(tickets);
                        break;
                    case 2:
                        addNewTicket(tickets, sc);
                        break;
                    case 3:
                        cancelTicket(tickets, sc);
                        break;
                    case 4:
                        findTicketById(tickets, sc);
                        break;
                    case 5:
                        showSortedByDate(tickets);
                        break;
                    case 6:
                        showStatistics(tickets);
                        break;
                    case 7:
                        saveCsv(tickets);
                        break;
                    case 8:
                        serializeAndExit(tickets);
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (TicketException te) {
                System.out.println("Error: " + te.getMessage());
            } catch (IOException ioe) {
                System.out.println("I/O Error: " + ioe.getMessage());
            } catch (Exception ex) {
                System.out.println("Unexpected error: " + ex.getMessage());
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n=== EVENT TICKET RESERVATION ===");
        System.out.println("1. View all tickets");
        System.out.println("2. Book new ticket");
        System.out.println("3. Cancel ticket");
        System.out.println("4. Find ticket by ID");
        System.out.println("5. Show tickets by date (sorted)");
        System.out.println("6. Show statistics (VIP/PREMIUM/REGULAR count)");
        System.out.println("7. Save to CSV");
        System.out.println("8. Serialize & Exit");
    }

    private static void displayAll(Map<Integer, EventTicket> tickets) {
        System.out.println("\n--- All Tickets ---");
        if (tickets.isEmpty()) {
            System.out.println("No tickets available.");
            return;
        }
        tickets.values().forEach(System.out::println);
    }

    private static void addNewTicket(Map<Integer, EventTicket> tickets, Scanner sc) throws TicketException, IOException {
        System.out.println("\n--- Add New Ticket ---");

        System.out.print("Ticket ID (int): ");
        int id = Integer.parseInt(sc.nextLine().trim());
        CollectionUtils.validateDuplicate(tickets, id);

        System.out.print("Event Name: ");
        String event = sc.nextLine().trim();

        System.out.print("Customer Name: ");
        String customer = sc.nextLine().trim();

        System.out.print("Ticket Type (VIP/PREMIUM/REGULAR): ");
        String typeStr = sc.nextLine().trim();
        TicketType type = CollectionUtils.parseTicketType(typeStr);

        System.out.print("Event Date (yyyy-MM-dd): ");
        String dateStr = sc.nextLine().trim();
        LocalDate date;
        try {
            date = LocalDate.parse(dateStr);
        } catch (DateTimeParseException dtpe) {
            throw new TicketException("Invalid date format. Use yyyy-MM-dd");
        }
        CollectionUtils.validateEventDate(date);

        EventTicket t = new EventTicket(id, event, customer, type, date);
        tickets.put(id, t);

        // append to CSV to persist new single line
        try {
            IOUtils.appendToCSV(t, CSV_FILE);
        } catch (IOException e) {
            // if append fails, still keep in memory but notify
            System.out.println("Warning: couldn't append to CSV: " + e.getMessage());
        }

        System.out.println("Ticket added: " + t);
    }

    private static void cancelTicket(Map<Integer, EventTicket> tickets, Scanner sc) throws TicketException {
        System.out.println("\n--- Cancel Ticket ---");
        System.out.print("Enter Ticket ID to cancel: ");
        int id = Integer.parseInt(sc.nextLine().trim());

        EventTicket removed = CollectionUtils.findById(tickets, id); // will throw if not found
        tickets.remove(id);
        System.out.println("Removed ticket: " + removed);
    }

    private static void findTicketById(Map<Integer, EventTicket> tickets, Scanner sc) throws TicketException {
        System.out.println("\n--- Find Ticket ---");
        System.out.print("Enter Ticket ID: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        EventTicket t = CollectionUtils.findById(tickets, id);
        System.out.println("Found: " + t);
    }

    private static void showSortedByDate(Map<Integer, EventTicket> tickets) {
        System.out.println("\n--- Tickets Sorted By Date ---");
        List<EventTicket> sorted = CollectionUtils.getSortedByDate(tickets);
        sorted.forEach(System.out::println);
    }

    private static void showStatistics(Map<Integer, EventTicket> tickets) {
        System.out.println("\n--- Ticket Statistics ---");
        Map<TicketType, Long> stats = CollectionUtils.getStatistics(tickets);
        for (TicketType tt : TicketType.values()) {
            System.out.println(tt + ": " + stats.getOrDefault(tt, 0L));
        }
    }

    private static void saveCsv(Map<Integer, EventTicket> tickets) throws IOException {
        IOUtils.saveToCSV(tickets, CSV_FILE);
        System.out.println("CSV saved.");
    }

    private static void serializeAndExit(Map<Integer, EventTicket> tickets) {
        try {
            IOUtils.serialize(tickets, BIN_FILE);
            System.out.println("Data serialized. Exiting now.");
        } catch (IOException e) {
            System.out.println("Failed to serialize: " + e.getMessage());
            System.out.println("Exiting without saving binary data.");
        }
    }
}
