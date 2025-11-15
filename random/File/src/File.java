
public class File {

}
package org;

import java.io.*;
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
        Booking toRemove = bookingList.stream()
                .filter(b -> b.bookingID == id)
                .findFirst()
                .orElse(null);

        if (toRemove != null) {
            bookingList.remove(toRemove);
            System.out.println("Booking Removed Successfully!");
        } else {
            System.out.println("Booking ID not found!");
        }
        return toRemove;
    }

    @Override
    public void listBookings() {
        bookingList.sort(Comparator.comparing(b -> b.serviceDate));
        bookingList.forEach(System.out::println);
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

    // ============================================================
    // 1) TEXT FILE READ/WRITE  (Already Present)
    // ============================================================

    public void saveToText(String file) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Booking b : bookingList) {
                bw.write(b.toCSV());
                bw.newLine();
            }
            System.out.println("Saved to text file: " + file);
        } catch (IOException e) {
            System.out.println("Text save error: " + e.getMessage());
        }
    }

    public void loadFromText(String file) {
        File f = new File(file);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                Booking b = parseLineToBooking(line);
                if (b != null) bookingList.add(b);
            }
            System.out.println("Loaded from text file.");
        } catch (IOException e) {
            System.out.println("Text load error: " + e.getMessage());
        }
    }

    private Booking parseLineToBooking(String line) {
        try {
            String[] p = line.split("\\|");

            int id = Integer.parseInt(p[0].trim());
            String name = p[1].trim();
            String vehicle = p[2].trim();
            ServiceType type = ServiceType.valueOf(p[3].trim());
            Date date = sdf.parse(p[4].trim());

            return new GarageBooking(id, name, vehicle, type, date);
        } catch (Exception e) {
            return null;
        }
    }

    // ============================================================
    // 2) BINARY FILE READ/WRITE (Byte Streams)
    // ============================================================

    public void saveBinary(String file) {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            for (Booking b : bookingList) {
                fos.write(b.toCSV().getBytes());
                fos.write("\n".getBytes());
            }
            System.out.println("Saved binary file: " + file);
        } catch (IOException e) {
            System.out.println("Binary save error: " + e.getMessage());
        }
    }

    public void loadBinary(String file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            String content = new String(fis.readAllBytes());
            for (String line : content.split("\n")) {
                Booking b = parseLineToBooking(line);
                if (b != null) bookingList.add(b);
            }
            System.out.println("Loaded binary file.");
        } catch (IOException e) {
            System.out.println("Binary load error: " + e.getMessage());
        }
    }

    // ============================================================
    // 3) DATA STREAMS (Primitive Read/Write)
    // ============================================================

    public void saveData(String file) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {

            dos.writeInt(bookingList.size());
            for (Booking b : bookingList) {
                dos.writeInt(b.bookingID);
                dos.writeUTF(b.customerName);
                dos.writeUTF(b.vehicleNumber);
                dos.writeUTF(b.serviceType.toString());
                dos.writeUTF(sdf.format(b.serviceDate));
            }

            System.out.println("Saved using DataOutputStream.");

        } catch (IOException e) {
            System.out.println("Data save error: " + e.getMessage());
        }
    }

    public void loadData(String file) {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(file))) {

            int count = dis.readInt();
            for (int i = 0; i < count; i++) {
                int id = dis.readInt();
                String name = dis.readUTF();
                String vehicle = dis.readUTF();
                ServiceType type = ServiceType.valueOf(dis.readUTF());
                Date date = sdf.parse(dis.readUTF());

                bookingList.add(new GarageBooking(id, name, vehicle, type, date));
            }

            System.out.println("Loaded using DataInputStream.");

        } catch (Exception e) {
            System.out.println("Data load error: " + e.getMessage());
        }
    }

    // ============================================================
    // 4) OBJECT SERIALIZATION  (Write entire ArrayList)
    // ============================================================

    public void saveObject(String file) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(bookingList);
            System.out.println("Serialized object file saved.");
        } catch (IOException e) {
            System.out.println("Object save error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadObject(String file) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            bookingList = (ArrayList<Booking>) ois.readObject();
            System.out.println("Serialized object file loaded.");
        } catch (Exception e) {
            System.out.println("Object load error: " + e.getMessage());
        }
    }

    // ============================================================
    // 5) RANDOM ACCESS FILE
    // ============================================================

    public void writeRandom(String file) {
        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {

            for (Booking b : bookingList) {
                raf.writeInt(b.bookingID);
            }

            System.out.println("RandomAccessFile write complete.");

        } catch (IOException e) {
            System.out.println("Random write error: " + e.getMessage());
        }
    }

    public void readRandom(String file) {
        try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {

            System.out.println("Reading all booking IDs using RandomAccessFile:");
            while (raf.getFilePointer() < raf.length()) {
                System.out.println("Booking ID: " + raf.readInt());
            }

        } catch (IOException e) {
            System.out.println("Random read error: " + e.getMessage());
        }
    }
}
