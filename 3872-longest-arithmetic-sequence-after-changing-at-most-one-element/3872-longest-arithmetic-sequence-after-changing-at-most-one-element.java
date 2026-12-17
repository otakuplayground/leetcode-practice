class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];
        int[] diff = new int[n];

        for (int i = 1; i < n; i++) {
            diff[i] = nums[i] - nums[i - 1];
        }

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = 2;
            if (i >= 2 && diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;
            if (i + 2 < n && diff[i + 1] == diff[i + 2]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);
            
            if (i >= 2) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i + 2 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            if (i > 0 && i + 1 < n) {
                int gap = nums[i + 1] - nums[i - 1];

                if (gap % 2 == 0) {
                    int d = gap / 2;

                    int l = 1;
                    int r = 1;

                    if (i >= 2 && diff[i - 1] == d) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n && diff[i + 2] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + r + 1);
                }
            }
        }

        return Math.min(ans, n);
    }
}