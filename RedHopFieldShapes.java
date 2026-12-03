public class RedHopFieldShapes {
    public static void main(String[] args) throws Exception {

        String ruta = "dataset/";

        // 1 - Read patterns 
        int[] x1 = new int[100];
        java.util.Scanner sc1 = new java.util.Scanner(new java.io.File(ruta + "sword.txt"));
        for (int i = 0; i < 100; i++) {
            x1[i] = sc1.nextInt();
        }
        sc1.close();

        int[] x2 = new int[100];
        java.util.Scanner sc2 = new java.util.Scanner(new java.io.File(ruta + "castle.txt"));
        for (int i = 0; i < 100; i++) {
            x2[i] = sc2.nextInt();
        }
        sc2.close();

        int[] x3 = new int[100];
        java.util.Scanner sc3 = new java.util.Scanner(new java.io.File(ruta + "shield.txt"));
        for (int i = 0; i < 100; i++) {
            x3[i] = sc3.nextInt();
        }
        sc3.close();

        int[] x4 = new int[100];
        java.util.Scanner sc4 = new java.util.Scanner(new java.io.File(ruta + "crown.txt"));
        for (int i = 0; i < 100; i++) {
            x4[i] = sc4.nextInt();
        }
        sc4.close();

        int n = 100;

        // 2 - Replace 0 with -1
        for (int i = 0; i < n; i++) {
            if (x1[i] == 0) x1[i] = -1;
            if (x2[i] == 0) x2[i] = -1;
            if (x3[i] == 0) x3[i] = -1;
            if (x4[i] == 0) x4[i] = -1;
        }

        // 4 - calculate outer products
        int x1tx1[][] = new int[n][n];
        int x2tx2[][] = new int[n][n];
        int x3tx3[][] = new int[n][n];
        int x4tx4[][] = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                x1tx1[i][j] = x1[i] * x1[j];
                x2tx2[i][j] = x2[i] * x2[j];
                x3tx3[i][j] = x3[i] * x3[j];
                x4tx4[i][j] = x4[i] * x4[j];
            }
        }

        // 5 - Add outer products
        int[][] W = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                W[i][j] = x1tx1[i][j] + x2tx2[i][j] + x3tx3[i][j] + x4tx4[i][j];
            }
        }

        // 6 - Set main diagonal to zero
        for (int i = 0; i < n; i++) {
            W[i][i] = 0;
        }

        // 7 - Read input pattern
        int[] result = new int[n];
        java.util.Scanner sc5 = new java.util.Scanner(new java.io.File(ruta + "input.txt"));
        for (int i = 0; i < 100; i++) {
            result[i] = sc5.nextInt();
        }
        sc5.close();

        for (int i = 0; i < n; i++) {
            if (result[i] == 0) result[i] = -1;
        }

        // 8 - Synchronous pattern retrieval
        int maxIterations = 100;
        boolean converged = false;

        for (int i = 0; i < maxIterations; i++) {

            int[] nextState = new int[n];

            for (int j = 0; j < n; j++) {

                int net = 0;

                for (int k = 0; k < n; k++) {
                    net += W[j][k] * result[k];
                }

                // 9 - Activation function
                nextState[j] = result[j];
                if (net > 0) {
                    nextState[j] = 1;
                } else if (net < 0) {
                    nextState[j] = -1;
                }

            }

            // 10 - Check convergence
            boolean same = true;
            for (int j = 0; j < n; j++) {
                if (nextState[j] != result[j]) {
                    same = false;
                    break;
                }
            }

            if (same) {
                converged = true;
                System.out.println("Converged at iteration: " + (i + 1));
                break;
            }

            result = nextState;
        }

        if (!converged) {
            System.out.println("Maximum iteration reached.");
        }

        // 11 - Print recovered pattern as 10 x 10 grid
        System.out.println("Result: ");
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] == 1 ? "##" : "  ");
            if ((i + 1) % 10 == 0) System.out.println();
        }
        

    }
}
