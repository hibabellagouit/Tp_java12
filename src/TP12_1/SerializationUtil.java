package TP12_1;

import java.io.*;
import java.nio.file.*;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public final class SerializationUtil {

    private SerializationUtil() {}

    public static void serializeEmployees(Path path, List<Employee> data) throws IOException {
        try (OutputStream fos = Files.newOutputStream(path);
             OutputStream gzos = new GZIPOutputStream(fos);
             ObjectOutputStream oos = new ObjectOutputStream(gzos)) {
            oos.writeObject(data);
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Employee> deserializeEmployees(Path path)
            throws IOException, ClassNotFoundException {
        try (InputStream fis = Files.newInputStream(path);
             InputStream gzis = new GZIPInputStream(fis);
             ObjectInputStream ois = new ObjectInputStream(gzis)) {
            return (List<Employee>) ois.readObject();
        }
    }

    public static void serializeEmployeesNoCompression(Path path, List<Employee> data) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(path))) {
            oos.writeObject(data);
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Employee> deserializeEmployeesNoCompression(Path path)
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            return (List<Employee>) ois.readObject();
        }
    }
}
