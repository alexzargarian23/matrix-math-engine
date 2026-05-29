public class multipplication {
    public int[][] multiply(int[][] a, int[][] b) {
        // Target dimension of the result matrix: Rows of A x Columns of B
        var result = new int[a.length][b[0].length];

        // i tracks rows of A
        for (int i = 0; i < a.length; i++) {
            // j tracks columns of B
            for (int j = 0; j < b[0].length; j++) {

                int sum = 0;
                // k walks across row i of A and down column j of B
                for (int k = 0; k < a[0].length; k++) {
                    sum += a[i][k] * b[k][j];
                }

                result[i][j] = sum;
            }
        }

        return result;
    }
}

