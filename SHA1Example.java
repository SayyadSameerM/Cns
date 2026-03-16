import java.security.MessageDigest;
import java.util.Scanner;

public class SHA1Example {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter text: ");
            String text = sc.nextLine();

            MessageDigest md = MessageDigest.getInstance("SHA-1");

            byte[] hashBytes = md.digest(text.getBytes());

            StringBuilder sb = new StringBuilder();

            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }

            System.out.println("Original Text : " + text);
            System.out.println("SHA-1 Message Digest : " + sb.toString());

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}