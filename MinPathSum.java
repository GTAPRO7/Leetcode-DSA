import java.util.Arrays;

public class MinPathSum {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n];

        dp[0] = grid[0][0];
        for (int j = 1; j < n; j++) {
            dp[j] = dp[j - 1] + grid[0][j];
        }

        for (int i = 1; i < m; i++) {
            dp[0] += grid[i][0];
            for (int j = 1; j < n; j++) {
                dp[j] = Math.min(dp[j], dp[j - 1]) + grid[i][j];
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        MinPathSum solution = new MinPathSum();

        int[][] grid1 = {
                { 1, 3, 1 },
                { 1, 5, 1 },
                { 4, 2, 1 }
        };
        System.out.println("Test Case 1:");
        System.out.println("Input:    " + Arrays.deepToString(grid1));
        System.out.println("Output:   " + solution.minPathSum(grid1));
        System.out.println("Expected: 7\n");

        int[][] grid2 = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };
        System.out.println("Test Case 2:");
        System.out.println("Input:    " + Arrays.deepToString(grid2));
        System.out.println("Output:   " + solution.minPathSum(grid2));
        System.out.println("Expected: 12\n");

        int[][] grid3 = { { 9 } };
        System.out.println("Test Case 3 (1x1 grid):");
        System.out.println("Input:    " + Arrays.deepToString(grid3));
        System.out.println("Output:   " + solution.minPathSum(grid3));
        System.out.println("Expected: 9");
    }
}