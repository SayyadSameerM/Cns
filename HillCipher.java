import java.util.Scanner;

public class HillCipher {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the 2x2 key matrix (space separated):");

        int[][] keyMatrix = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                keyMatrix[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Enter plaintext (in uppercase, no spaces):");
        String plaintext = scanner.next();

        // Make length even
        if (plaintext.length() % 2 != 0) {
            plaintext += "X";
        }

        int[] plaintextVector = new int[plaintext.length()];

        for (int i = 0; i < plaintext.length(); i++) {
            plaintextVector[i] = plaintext.charAt(i) - 'A';
        }

        StringBuilder ciphertext = new StringBuilder();

        for (int i = 0; i < plaintextVector.length; i += 2) {

            int[] cipherVector = new int[2];

            for (int j = 0; j < 2; j++) {
                cipherVector[j] =
                        (keyMatrix[j][0] * plaintextVector[i] +
                         keyMatrix[j][1] * plaintextVector[i + 1]) % 26;
            }

            for (int value : cipherVector) {
                ciphertext.append((char) (value + 'A'));
            }
        }

        System.out.println("Cipher Text: " + ciphertext);

        scanner.close();
    }
}