package TP12_1;


import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Path file = Path.of("employees.ser.gz");

        List<Employee> staff = new ArrayList<>();
        staff.add(new Employee(1, "Youssef", 3000.0, "pwdYoussef"));
        staff.add(new Employee(2, "Fatima", 3500.5, "pwdFatima"));
        staff.add(new Employee(3, "Omar", 2800.75, "pwdOmar"));

        SerializationUtil.serializeEmployees(file, staff);
        System.out.println("→ Sérialisation OK : " + file);

        List<Employee> loaded = SerializationUtil.deserializeEmployees(file);
        System.out.println("→ Désérialisation OK, objets restaurés :");
        loaded.forEach(e -> System.out.println("  " + e + " (password raw = " + e.getPassword() + ")"));
    }
}
