class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> res = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                // Founding the top-left corner of the group
                if(land[i][j] == 1) {
                    int r1 = i;
                    int c1 = j;

                    // Finding the bottom-right column
                    int c2 = j;
                    while(c2 < n && land[i][c2] == 1)
                        c2++;

                    c2--;

                    // Finding the bottom-right row
                    int r2 = i;
                    while(r2 < m && land[r2][j] == 1)
                        r2++;

                    r2--;

                    // Storing the coordinates
                    res.add(new int[]{r1, c1, r2, c2});

                    // Marking the entire group as visited
                    for(int x = r1; x <= r2; x++) {
                        for(int y = c1; y <= c2; y++)
                            land[x][y] = 0;
                    }
                }
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}
