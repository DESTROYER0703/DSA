class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> groups = new ArrayList<>();
        int rows = land.length;
        int cols = land[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (isTopLeftCorner(land, r, c)) {
                    groups.add(findGroup(land, r, c));
                }
            }
        }
        return groups.toArray(new int[0][]);
    }

   
    private boolean isTopLeftCorner(int[][] land, int r, int c) {
        if (land[r][c] != 1) {
            return false;
        }
        boolean noFarmlandAbove = r == 0 || land[r - 1][c] == 0;
        boolean noFarmlandLeft = c == 0 || land[r][c - 1] == 0;
        return noFarmlandAbove && noFarmlandLeft;
    }

    
    private int[] findGroup(int[][] land, int top, int left) {
        int bottom = top;
        int right = left;

        while (bottom + 1 < land.length && land[bottom + 1][left] == 1) {
            bottom++;
        }
        while (right + 1 < land[0].length && land[top][right + 1] == 1) {
            right++;
        }
        return new int[] {top, left, bottom, right};
    }
}