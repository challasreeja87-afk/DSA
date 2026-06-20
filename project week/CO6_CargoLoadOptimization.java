public class CO6_CargoLoadOptimization {

    static int knapsack(int[] weights, int[] values, int capacity, int n) {
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                if (i == 0 || w == 0) {
                    dp[i][w] = 0;
                } else if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        values[i - 1] + dp[i - 1][w - weights[i - 1]],
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        return dp[n][capacity];
    }

    public static void main(String[] args) {
        // Shipment item weights and values
        int[] weights = {2, 3, 4, 5};
        int[] values = {40, 50, 70, 80};

        int capacity = 5; // Vehicle cargo capacity
        int n = values.length;

        int maxValue = knapsack(weights, values, capacity, n);

        System.out.println("Maximum shipment value that can be loaded = " + maxValue);
    }
}