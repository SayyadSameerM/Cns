import java.util.Scanner;

public class Substitution {

    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String SUB_KEY = "QWERTYUIOPASDFGHJKLZXCVBNM";

    // Encryption Method
    public static String encrypt(String text) {

        text = text.toUpperCase();
        StringBuilder encrypted = new StringBuilder();

        for (char ch : text.toCharArray()) {

            if (ALPHABET.indexOf(ch) != -1) {
                int index = ALPHABET.indexOf(ch);
                encrypted.append(SUB_KEY.charAt(index));
            }
            else {
                encrypted.append(ch);
            }
        }

        return encrypted.toString();
    }

    // Decryption Method
    public static String decrypt(String text) {

        text = text.toUpperCase();
        StringBuilder decrypted = new StringBuilder();

        for (char ch : text.toCharArray()) {

            if (SUB_KEY.indexOf(ch) != -1) {
                int index = SUB_KEY.indexOf(ch);
                decrypted.append(ALPHABET.charAt(index));
            }
            else {
                decrypted.append(ch);
            }
        }

        return decrypted.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Substitution Cipher Program ===");

        System.out.print("Enter text: ");
        String input = sc.nextLine();

        String encrypted = encrypt(input);
        String decrypted = decrypt(encrypted);

        System.out.println("\nEncrypted Text: " + encrypted);
        System.out.println("Decrypted Text: " + decrypted);

        sc.close();
    }
}