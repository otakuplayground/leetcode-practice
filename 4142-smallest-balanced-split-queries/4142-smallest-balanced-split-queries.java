class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        String toravenilu = s;

        int n = s.length();
        int q = queries.length;

        int[] first = new int[26];
        int[] last = new int[26];

        java.util.Arrays.fill(first, n);

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            first[c] = Math.min(first[c], i);
            last[c] = i;
        }

        int[][] cache = new int[26][26];
        for (int[] row : cache) {
            java.util.Arrays.fill(row, -2);
        }

        int[] ans = new int[q];

        for (int k = 0; k < q; k++) {
            int l = queries[k].charAt(0) - 'a';
            int r = queries[k].charAt(1) - 'a';

            if (cache[l][r] != -2) {
                ans[k] = cache[l][r];
                continue;
            }

            int left = 0, right = 0;

            for (int c = l; c <= r; c++) {
                if (first[c] < n) {
                    right |= 1 << c;
                }
            }

            int res = -1;

            for (int i = 0; i < n - 1; i++) {
                int c = s.charAt(i) - 'a';

                if (first[c] == i) {
                    left |= 1 << c;
                }

                if (last[c] == i) {
                    right &= ~(1 << c);
                }

                if (Integer.bitCount(left & mask(l, r)) ==
                    Integer.bitCount(right)) {
                    res = i;
                    break;
                }
            }

            cache[l][r] = res;
            ans[k] = res;
        }

        return ans;
    }

    private int mask(int l, int r) {
        return ((1 << (r - l + 1)) - 1) << l;
    }
}