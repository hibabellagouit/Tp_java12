package TP12_1;


import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;


public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String name;
    private final double salary;

    private transient String password;

    private String encryptedPassword;

    public Employee(int id, String name, double salary, String password) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.password = password;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public String getPassword() { return password; }

    @Override
    public String toString() {
        String pwd = (password == null ? "null" : "●●●");
        return String.format("Employee[id=%d, name=%s, salary=%.2f, password=%s]",
                id, name, salary, pwd);
    }

    // ----- simple AES demo (production : utiliser un keystore / KMS !) -----
    private static final String AES_ALGO = "AES";
    // clé de démonstration : 16 octets (AES-128). En vrai : stocker ailleurs.
    private static final byte[] DEMO_KEY = "ChangeMeToSecret!".getBytes(StandardCharsets.UTF_8);

    private static SecretKeySpec demoKey() {
        byte[] key = new byte[16];
        System.arraycopy(DEMO_KEY, 0, key, 0, Math.min(DEMO_KEY.length, 16));
        return new SecretKeySpec(key, AES_ALGO);
    }

    private static String encrypt(String plain) throws Exception {
        if (plain == null) return null;
        Cipher c = Cipher.getInstance(AES_ALGO);
        c.init(Cipher.ENCRYPT_MODE, demoKey());
        byte[] enc = c.doFinal(plain.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(enc);
    }

    private static String decrypt(String base64) throws Exception {
        if (base64 == null) return null;
        Cipher c = Cipher.getInstance(AES_ALGO);
        c.init(Cipher.DECRYPT_MODE, demoKey());
        byte[] dec = Base64.getDecoder().decode(base64);
        return new String(c.doFinal(dec), StandardCharsets.UTF_8);
    }

    private void writeObject(ObjectOutputStream oos) throws IOException {
        try {
            this.encryptedPassword = encrypt(this.password);
        } catch (Exception e) {
            this.encryptedPassword = null;
        }
        oos.defaultWriteObject(); 
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject(); 
        try {
            this.password = decrypt(this.encryptedPassword);
        } catch (Exception e) {
            this.password = null; 
        }
    }
}
