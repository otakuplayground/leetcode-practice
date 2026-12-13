import java.util.*;

class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        String toravenilu = s;
        int n = s.length();

        int[] first = new int[26];
        int[] last = new int[26];

        Arrays.fill(first, n);

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            first[c] = Math.min(first[c], i);
            last[c] = i;
        }

        int[][] cache = new int[26][26];

        for (int[] row : cache) {
            Arrays.fill(row, -2);
        }

        int[] ans = new int[queries.length];

        for (int q = 0; q < queries.length; q++) {
            int l = queries[q].charAt(0) - 'a';
            int r = queries[q].charAt(1) - 'a';

            if (cache[l][r] != -2) {
                ans[q] = cache[l][r];
                continue;
            }

            int[] pos = new int[105];
            int size = 0;

            pos[size++] = 0;

            for (int c = l; c <= r; c++) {
                if (first[c] == n) continue;

                pos[size++] = first[c];
                pos[size++] = last[c];

                if (first[c] + 1 < n - 1)
                    pos[size++] = first[c] + 1;

                if (last[c] + 1 < n - 1)
                    pos[size++] = last[c] + 1;
            }

            Arrays.sort(pos, 0, size);

            int result = -1;
            int prev = -1;

            for (int k = 0; k < size; k++) {
                int i = pos[k];

                if (i == prev || i >= n - 1) continue;
                prev = i;

                int left = 0;
                int right = 0;

                for (int c = l; c <= r; c++) {
                    if (first[c] <= i)
                        left++;

                    if (last[c] > i)
                        right++;
                }

                if (left == right) {
                    result = i;
                    break;
                }
            }

            cache[l][r] = result;
            ans[q] = result;
        }

        return ans;
    }
}