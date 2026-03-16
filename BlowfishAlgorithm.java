import java.util.Base64;
import java.util.Scanner;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class BlowfishAlgorithm {

    public static void main(String[] args) {
        try {

            Scanner sc = new Scanner(System.in);

            // Step 1: Input from user
            System.out.print("Enter text to encrypt: ");
            String plainText = sc.nextLine();

            System.out.print("Enter a key (8 to 16 characters recommended): ");
            String keyText = sc.nextLine();

            // Step 2: Create secret key
            SecretKeySpec key = new SecretKeySpec(keyText.getBytes(), "Blowfish");

            // Step 3: Create cipher instance
            Cipher cipher = Cipher.getInstance("Blowfish");

            // Step 4: Encrypt the plaintext
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());

            // Convert encrypted bytes to Base64
            String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);
            System.out.println("Encrypted Text: " + encryptedText);

            // Step 5: Decrypt the ciphertext
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));

            String decryptedText = new String(decryptedBytes);
            System.out.println("Decrypted Text: " + decryptedText);

            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}