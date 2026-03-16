import java.util.Scanner;

public class RSA {

    // Method to find gcd
    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        else
            return gcd(b, a % b);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first prime number p: ");
        int p = sc.nextInt();

        System.out.print("Enter second prime number q: ");
        int q = sc.nextInt();

        int n = p * q;
        int phi = (p - 1) * (q - 1);

        System.out.println("n = " + n);
        System.out.println("phi(n) = " + phi);

        int e;

        for (e = 2; e < phi; e++) {
            if (gcd(e, phi) == 1) {
                break;
            }
        }

        int d = 0;
        int k = 1;

        while (true) {
            k = k + phi;
            if (k % e == 0) {
                d = k / e;
                break;
            }
        }

        System.out.println("Public Key (e,n) = (" + e + ", " + n + ")");
        System.out.println("Private Key (d,n) = (" + d + ", " + n + ")");

        System.out.print("\nEnter message (number) to encrypt: ");
        int msg = sc.nextInt();

        double cipher = Math.pow(msg, e) % n;
        System.out.println("Encrypted message: " + (int) cipher);

        double decrypted = Math.pow(cipher, d) % n;
        System.out.println("Decrypted message: " + (int) decrypted);

        sc.close();
    }
}