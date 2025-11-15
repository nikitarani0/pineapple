package org;

import java.io.*;
import java.time.LocalDate;
import java.util.*;


public class IOUtils {

    // ==========================================================
    // 1) SAVE MAP TO CSV FILE (overwrite)
    // ==========================================================
    public static void saveToCSV(Map<Integer, EventTicket> map, String filename) throws IOException {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {

            for (EventTicket t : map.values()) {
                bw.write(t.getTicketId() + "," +
                        t.getEventName() + "," +
                        t.getCustomerName() + "," +
                        t.getType() + "," +
                        t.getEventDate() + "," +
                        t.getPrice());
                bw.newLine();
            }
        }
        System.out.println("✔ CSV saved successfully to: " + filename);
    }

    // ==========================================================
    // 2) LOAD MAP FROM CSV FILE (if exists)
    // ==========================================================
    public static Map<Integer, EventTicket> loadFromCSV(String filename) throws IOException {

        File f = new File(filename);
        Map<Integer, EventTicket> map = new HashMap<>();

        if (!f.exists()) {
            System.out.println("CSV file not found. Skipping load.");
            return map;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {

            String line;
            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] arr = line.split(",");

                int id = Integer.parseInt(arr[0].trim());
                String event = arr[1].trim();
                String name = arr[2].trim();
                TicketType type = TicketType.valueOf(arr[3].trim());
                LocalDate date = LocalDate.parse(arr[4].trim());
                double price = Double.parseDouble(arr[5].trim());

                EventTicket ticket = new EventTicket(id, event, name, type, date);
                ticket.setPrice(price); // keep original CSV price

                map.put(id, ticket);
            }
        }

        System.out.println("✔ CSV loaded successfully from: " + filename);
        return map;
    }

    // ==========================================================
    // 3) APPEND ONLY ONE LINE TO CSV
    // ==========================================================
    public static void appendToCSV(EventTicket t, String filename) throws IOException {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename, true))) {

            bw.write(t.getTicketId() + "," +
                    t.getEventName() + "," +
                    t.getCustomerName() + "," +
                    t.getType() + "," +
                    t.getEventDate() + "," +
                    t.getPrice());

            bw.newLine();
        }

        System.out.println("✔ Ticket appended to CSV.");
    }

    // ==========================================================
    // 4) SERIALIZE entire map (binary)
    // ==========================================================
    public static void serialize(Map<Integer, EventTicket> map, String filename) throws IOException {

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(map);
        }

        System.out.println("✔ Data serialized to binary file: " + filename);
    }

    // ==========================================================
    // 5) DESERIALIZE entire map (binary)
    // ==========================================================
    @SuppressWarnings("unchecked")
    public static Map<Integer, EventTicket> deserialize(String filename)
            throws IOException, ClassNotFoundException {

        File f = new File(filename);
        if (!f.exists()) {
            System.out.println("Binary file not found. Starting fresh.");
            return new HashMap<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {

            Map<Integer, EventTicket> map = (Map<Integer, EventTicket>) in.readObject();
            System.out.println("✔ Binary data loaded from: " + filename);
            return map;
        }
    }

    // ==========================================================
    // 6) DELETE A FILE
    // ==========================================================
    public static void deleteFile(String filename) {

        File f = new File(filename);

        if (f.exists() && f.delete()) {
            System.out.println("✔ File deleted: " + filename);
        } else {
            System.out.println("✘ Unable to delete file: " + filename);
        }
    }

}
