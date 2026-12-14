
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        int ans = 0;

      
        for (int i = m - 1; i >= 0; i--) {
            int right = 0;

            for (int j = n - 1; j >= 0; j--) {
                int down = dp[j];
                int left = j > 0 ? dp[j - 1] : 0;

                if (grid[i][j] == 0) {
                    dp[j] = 0;
                } else {
                    dp[j] = (i == m - 1 || j == 0 || j == n - 1)
                        ? 1
                        : 1 + Math.min(left, Math.min(down, right));

                    ans += dp[j] - 1;
                }

                right = down;
            }
        }

 
        for (int i = 0; i < m; i++) {
            int left = 0;

            for (int j = 0; j < n; j++) {
                int up = dp[j];
                int right = j + 1 < n ? dp[j + 1] : 0;

                if (grid[i][j] == 0) {
                    dp[j] = 0;
                } else {
                    dp[j] = (i == 0 || j == 0 || j == n - 1)
                        ? 1
                        : 1 + Math.min(left, Math.min(up, right));

                    ans += dp[j] - 1;
                }

                left = up;
            }
        }

        return ans;
    }
}
