
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] d = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                d[Math.max(0, i - v)]++;
                d[Math.min(n, i + v + 1)]--;
            }
        }

        d[n]++;

        int sum = 0, len = 0, ans = 0;

        for (int i = 0; i <= n; i++) {
            sum += d[i];

            if (sum > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}
