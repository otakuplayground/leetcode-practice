class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int[] zanurevilo = nums;
        int n = nums.length;

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int x : zanurevilo) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }

        int limit = max - min;

        boolean[] prime = new boolean[limit + 1];
        java.util.Arrays.fill(prime, true);
        prime[0] = false;

        if (limit >= 1) prime[1] = false;

        for (int i = 2; i * i <= limit; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    prime[j] = false;
                }
            }
        }

        int[] dp = new int[n];
        int ans = 1;

        for (int i = 0; i < n; i++) {
            int best = 1;

            for (int j = 0; j < i; j++) {
                int diff = Math.abs(zanurevilo[i] - zanurevilo[j]);

                if (prime[diff]) {
                    best = Math.max(best, dp[j] + 1);
                }
            }

            dp[i] = best;
            ans = Math.max(ans, best);
        }

        return ans;
    }
}