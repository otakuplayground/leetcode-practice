
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {
                    int[] bottomRight = new int[2];

                    dfs(land, i, j, bottomRight);

                    result.add(new int[]{
                        i, j,
                        bottomRight[0],
                        bottomRight[1]
                    });
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int[][] land, int r, int c, int[] bottomRight) {

        int m = land.length;
        int n = land[0].length;

        if (r < 0 || c < 0 || r >= m || c >= n ||
            land[r][c] == 0) {
            return;
        }

        land[r][c] = 0; // Mark visited

        bottomRight[0] = Math.max(bottomRight[0], r);
        bottomRight[1] = Math.max(bottomRight[1], c);

        dfs(land, r + 1, c, bottomRight);
        dfs(land, r - 1, c, bottomRight);
        dfs(land, r, c + 1, bottomRight);
        dfs(land, r, c - 1, bottomRight);
    }
}
