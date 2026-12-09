
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];

        for (char[] m : mappings) {
            canReplace[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m) {
                char a = s.charAt(i + j);
                char b = sub.charAt(j);

                if (a != b && !canReplace[b][a]) {
                    break;
                }

                j++;
            }

            if (j == m) return true;
        }

        return false;
    }
}
