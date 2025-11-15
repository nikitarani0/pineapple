package org;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class BookingServiceImplementation implements BookingService {

    List<Booking> bookingList = new ArrayList<>();
    private SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

    public List<Booking> getBookings() {
        return bookingList;
    }

    @Override
    public void addBooking(Booking b) {
        bookingList.add(b);
        System.out.println("Booking Added Successfully!");
    }

    @Override
    public Booking removeBooking(int id) {

        Booking toRemove = null;

        for (Booking b : bookingList) {
            if (b.bookingID == id) {
                toRemove = b;
                break;
            }
        }

        if (toRemove != null) {
            bookingList.remove(toRemove);
            System.out.println("Booking Removed Successfully!");
            return toRemove;
        } else {
            System.out.println("Booking ID not found!");
        }

        return null;
    }

    @Override
    public void listBookings() {

        bookingList.sort(Comparator.comparing(b -> b.serviceDate));

        for (Booking b : bookingList) {
            System.out.println(b);
        }
    }

    @Override
    public void displayBookingSummary() {

        long reg = bookingList.stream().filter(b -> b.serviceType == ServiceType.REGULAR).count();
        long rep = bookingList.stream().filter(b -> b.serviceType == ServiceType.REPAIR).count();
        long clean = bookingList.stream().filter(b -> b.serviceType == ServiceType.CLEANING).count();

        System.out.println("\n---- Booking Summary ----");
        System.out.println("Total Bookings: " + bookingList.size());
        System.out.println("REGULAR: " + reg);
        System.out.println("REPAIR: " + rep);
        System.out.println("CLEANING: " + clean);
        System.out.println("-------------------------\n");
    }

    // ===== FILE HANDLING =====

    public void saveToFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {

            for (Booking b : bookingList) {
                bw.write(b.toCSV());
                bw.newLine();
            }

            System.out.println("Bookings saved to " + filename);

        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {

        File f = new File(filename);
        if (!f.exists()) {
            System.out.println("No existing file found. Starting fresh.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {

            String line;
            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                Booking b = parseLineToBooking(line);
                if (b != null) bookingList.add(b);
            }

            System.out.println("Loaded existing bookings.");

        } catch (IOException e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        }
    }

    private Booking parseLineToBooking(String line) {

        String[] p = line.split("\\|");

        if (p.length < 5) return null;

        try {
            int id = Integer.parseInt(p[0].trim());
            String name = p[1].trim();
            String vehicle = p[2].trim();
            ServiceType type = ServiceType.valueOf(p[3].trim());
            Date date = sdf.parse(p[4].trim());

            return new GarageBooking(id, name, vehicle, type, date);

        } catch (Exception e) {
            System.out.println("Invalid line: " + line);
            return null;
        }
    }
}
