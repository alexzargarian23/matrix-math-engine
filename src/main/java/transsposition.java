public class transsposition implements transpositionInterface {


    public int[][] transpose(int[][] a) {
        var arr = new int[a[0].length][a.length];
        for (int i = 0; i < a[0].length; i++) {
            for (int j = 0; j < a.length; j++) {
                arr[i][j] = a[j][i];
            }

        }
        return arr;
    }
}