import org.junit.jupiter.api.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class SerializationTest {
    @Test
    void roundTrip() throws Exception {
        Path tmp = Files.createTempFile("emps", ".ser.gz");
        List<Employee> staff = List.of(
            new Employee(1,"A",100.0,"p1"),
            new Employee(2,"B",200.0,"p2")
        );
        SerializationUtil.serializeEmployees(tmp, staff);
        List<Employee> restored = SerializationUtil.deserializeEmployees(tmp);
        Assertions.assertEquals(2, restored.size());
        Assertions.assertEquals("A", restored.get(0).getName());
        // si on chiffre/déchiffre dans write/read, on peut tester le password:
        Assertions.assertEquals("p1", restored.get(0).getPassword());
    }
}
