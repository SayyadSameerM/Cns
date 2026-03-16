public class SimpleRijndael {

    static int[] sbox = {
        0x63,0x7c,0x77,0x7b,0xf2,0x6b,0x6f,0xc5,
        0x30,0x01,0x67,0x2b,0xfe,0xd7,0xab,0x76
    };

    static void subBytes(int[][] state) {
        for(int i=0;i<4;i++) {
            for(int j=0;j<4;j++) {
                state[i][j] = sbox[state[i][j] % 16];
            }
        }
    }

    static void shiftRows(int[][] state) {
        for(int i=1;i<4;i++) {
            int[] temp = new int[4];
            for(int j=0;j<4;j++) {
                temp[j] = state[i][(j+i)%4];
            }
            state[i] = temp;
        }
    }

    static void mixColumns(int[][] state) {
        for(int j=0;j<4;j++) {

            int temp = state[0][j] ^ state[1][j] ^ state[2][j] ^ state[3][j];

            state[0][j] ^= temp;
            state[1][j] ^= temp;
            state[2][j] ^= temp;
            state[3][j] ^= temp;
        }
    }

    static void addRoundKey(int[][] state, int[][] key) {
        for(int i=0;i<4;i++) {
            for(int j=0;j<4;j++) {
                state[i][j] ^= key[i][j];
            }
        }
    }

    static void printState(int[][] state) {
        for(int i=0;i<4;i++) {
            for(int j=0;j<4;j++) {
                System.out.printf("%02X ", state[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] state = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,0}
        };

        int[][] key = {
                {1,1,1,1},
                {1,1,1,1},
                {1,1,1,1},
                {1,1,1,1}
        };

        System.out.println("Initial State:");
        printState(state);

        addRoundKey(state, key);
        subBytes(state);
        shiftRows(state);
        mixColumns(state);

        System.out.println("\nAfter One Round:");
        printState(state);
    }
}