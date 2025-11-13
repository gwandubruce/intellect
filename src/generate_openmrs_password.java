import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class generate_openmrs_password {
    public static void main(String[] args) {
        String password = "Admin123";
        String salt = generateSalt();

        // OpenMRS uses SHA-256(password + salt)
        String hash = hashPassword(password, salt);

        System.out.println("Password: " + password);
        System.out.println("Salt: " + salt);
        System.out.println("Hash: " + hash);
        System.out.println("");
        System.out.println("SQL UPDATE command:");
        System.out.println("UPDATE users SET password = '" + hash + "', salt = '" + salt + "' WHERE username = 'admin' AND retired = 0;");
    }

    private static String generateSalt() {
        // Generate 32 random bytes (64 hex characters)
        java.util.Random random = new java.util.Random();
        StringBuilder salt = new StringBuilder();
        for (int i = 0; i < 32; i++) {
            salt.append(String.format("%02x", random.nextInt(256)));
        }
        return salt.toString();
    }

    private static String hashPassword(String password, String salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            // OpenMRS concatenates password + salt as strings
            String passwordWithSalt = password + salt;
            byte[] hashBytes = digest.digest(passwordWithSalt.getBytes("UTF-8"));

            // Convert to hex string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
}
