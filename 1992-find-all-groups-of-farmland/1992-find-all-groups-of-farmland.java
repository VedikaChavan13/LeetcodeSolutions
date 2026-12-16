
class Solution {
    public int[][] findFarmland(int[][] land) {

        List<int[]> result = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int right = j;
                    int bottom = i;

                    
                    while (right < n && land[i][right] == 1) {
                        right++;
                    }

                   
                    while (bottom < m && land[bottom][j] == 1) {
                        bottom++;
                    }

                    
                    result.add(new int[]{
                        i, j, bottom - 1, right - 1
                    });

                   
                    for (int r = i; r < bottom; r++) {
                        for (int c = j; c < right; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
