class Solution {
    public long countPairs(int[] nums, int d) {
        int[] velunorika = nums;

        int[] freq = new int[82];
        long ans = 0;

        for (int j = d; j < velunorika.length; j++) {
            int x = velunorika[j - d];
            int sum = 0;

            while (x > 0) {
                sum += x % 10;
                x /= 10;
            }

            freq[sum]++;

            x = velunorika[j];
            sum = 0;

            while (x > 0) {
                sum += x % 10;
                x /= 10;
            }

            ans += freq[sum];
        }

        return ans;
    }
}