import java.util.Scanner;

public class SimpleDES {

    private static final int[][] S_BOX = {
        {3, 8, 15, 1},
        {10, 6, 5, 11},
        {14, 9, 0, 7},
        {2, 12, 4, 13}
    };

    private static final int KEY = 0b1010;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a 4-bit binary message (e.g., 1011): ");
        String input = scanner.next();

        int message = Integer.parseInt(input, 2);

        System.out.println("Original message: " + input);

        int encryptedMessage = encrypt(message);
        System.out.println("Encrypted message: " + toBinaryString(encryptedMessage, 4));

        int decryptedMessage = decrypt(encryptedMessage);
        System.out.println("Decrypted message: " + toBinaryString(decryptedMessage, 4));

        scanner.close();
    }

    private static int encrypt(int message) {
        int xorResult = message ^ KEY;
        return substitute(xorResult);
    }

    private static int decrypt(int cipherText) {
        int reversed = reverseSubstitute(cipherText);
        return reversed ^ KEY;
    }

    private static int substitute(int value) {
        int row = (value & 0b1100) >> 2;
        int col = value & 0b0011;
        return S_BOX[row][col];
    }

    private static int reverseSubstitute(int value) {

        for (int row = 0; row < S_BOX.length; row++) {
            for (int col = 0; col < S_BOX[row].length; col++) {

                if (S_BOX[row][col] == value) {
                    return (row << 2) | col;
                }

            }
        }

        return -1;
    }

    private static String toBinaryString(int value, int bits) {
        return String.format("%" + bits + "s",
                Integer.toBinaryString(value)).replace(' ', '0');
    }
}