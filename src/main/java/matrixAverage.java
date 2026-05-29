public class matrixAverage {

    public double avg(int[][] a) {
        double sum = 0; // Stick to double for maximum precision

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                sum += a[i][j];
            }
        }

        // Calculate total count of numbers in the matrix
        int totalElements = a.length * a[0].length;

        // Divide sum by total elements to get the actual average
        return sum / totalElements;
    }
}