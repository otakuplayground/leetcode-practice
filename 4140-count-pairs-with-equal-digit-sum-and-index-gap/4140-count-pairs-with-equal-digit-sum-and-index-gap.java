class Solution {
    public long countPairs(int[] nums, int d) {
        int[] velunorika = nums;
        int n = nums.length;

        int[] sum = new int[n];

        for (int i = 0; i < n; i++) {
            int x = nums[i], s = 0;

            while (x > 0) {
                s += x % 10;
                x /= 10;
            }

            sum[i] = s;
        }

        int[] freq = new int[82];
        long ans = 0;

        for (int j = d; j < n; j++) {
            freq[sum[j - d]]++;
            ans += freq[sum[j]];
        }

        return ans;
    }
}