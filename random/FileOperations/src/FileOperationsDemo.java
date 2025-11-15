import java.io.*;
import java.util.*;

class Student implements Serializable {
    int id;
    String name;
    float marks;

    public Student(int id, String name, float marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + marks;
    }
}

public class FileOperationsDemo {

    public static void main(String[] args) {
        try {
            textFileWrite();
            textFileRead();

            binaryFileWrite();
            binaryFileRead();

            dataFileWrite();
            dataFileRead();

            objectFileWrite();
            objectFileRead();

            randomAccessDemo();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // =====================================
    // 1) TEXT FILE (Character Streams)
    // =====================================
    static void textFileWrite() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("textfile.txt"));
        bw.write("Hello Java File Handling!\n");
        bw.write("This is a text file example.");
        bw.close();
        System.out.println("[TEXT WRITE] Completed");
    }

    static void textFileRead() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("textfile.txt"));
        String line;

        System.out.println("\n[TEXT READ]");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
    }

    // =====================================
    // 2) BINARY FILE (Byte Streams)
    // =====================================
    static void binaryFileWrite() throws IOException {
        FileOutputStream fos = new FileOutputStream("binaryfile.dat");
        String msg = "Binary File Example";
        fos.write(msg.getBytes());
        fos.close();
        System.out.println("\n[BINARY WRITE] Completed");
    }

    static void binaryFileRead() throws IOException {
        FileInputStream fis = new FileInputStream("binaryfile.dat");
        int data;

        System.out.println("\n[BINARY READ]");
        while ((data = fis.read()) != -1) {
            System.out.print((char) data);
        }
        System.out.println();
        fis.close();
    }

    // =====================================
    // 3) DATA FILE (Primitive Values)
    // =====================================
    static void dataFileWrite() throws IOException {
        DataOutputStream dos = new DataOutputStream(new FileOutputStream("datafile.dat"));

        dos.writeInt(101);
        dos.writeUTF("Amit");
        dos.writeDouble(95.5);

        dos.close();
        System.out.println("\n[DATA WRITE] Completed");
    }

    static void dataFileRead() throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream("datafile.dat"));

        System.out.println("\n[DATA READ]");
        System.out.println("ID: " + dis.readInt());
        System.out.println("Name: " + dis.readUTF());
        System.out.println("Marks: " + dis.readDouble());

        dis.close();
    }

    // =====================================
    // 4) OBJECT SERIALIZATION
    // =====================================
    static void objectFileWrite() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("objectfile.dat"));

        Student s = new Student(1, "Nisheeta", 98.5f);
        oos.writeObject(s);

        oos.close();
        System.out.println("\n[OBJECT WRITE] Completed");
    }

    static void objectFileRead() throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("objectfile.dat"));

        System.out.println("\n[OBJECT READ]");
        Student s = (Student) ois.readObject();
        System.out.println(s);

        ois.close();
    }

    // =====================================
    // 5) RANDOM ACCESS FILE
    // =====================================
    static void randomAccessDemo() throws IOException {
        RandomAccessFile raf = new RandomAccessFile("random.txt", "rw");

        // Write at beginning
        raf.writeUTF("Hello Random Access File!");

        // Move file pointer to beginning
        raf.seek(0);

        System.out.println("\n[RANDOM ACCESS READ]");
        System.out.println(raf.readUTF());

        raf.close();
    }
}
