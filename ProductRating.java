public class ProductRating {
    public static void main(String[] args) {
        int[][] ratings = {
            {4, 5, 4},
            {3, 5, 3},
            {4, 5, 3},
            {1, 2, 1}
        };

        String[] headers = {"Product", "Packaging", "Delivery"};

        System.out.println("Rating\tProduct\tPackaging\tDelivery");

        // Calculate average of each criterion
        double[] avgCriteria = new double[3];
        for (int col = 0; col < 3; col++) {
            int sum = 0;
            for (int row = 0; row < 4; row++) {
                sum += ratings[row][col];
            }
            avgCriteria[col] = sum / 4.0;
        }

        System.out.printf("Average\t%.2f\t%.2f\t%.2f\n\n", 
            avgCriteria[0], avgCriteria[1], avgCriteria[2]);

        // Calculate average per customer
        for (int i = 0; i < ratings.length; i++) {
            int sum = 0;
            for (int j = 0; j < ratings[i].length; j++) {
                sum += ratings[i][j];
            }
            double avg = sum / 3.0;
            System.out.printf("Customer %d provide the average rating %.2f\n", i + 1, avg);
        }
    }
}
