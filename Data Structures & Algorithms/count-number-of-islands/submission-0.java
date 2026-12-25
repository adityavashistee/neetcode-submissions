class Solution {
    
    int[][] directions = new int[][] {{-1,0}, {0,-1}, {1,0}, {0,1}};

    public int numIslands(char[][] grid) {
        int[][] visited = new int[grid.length][grid[0].length];
        int numIslands = 0;
        for (int i=0; i<grid.length; i++) {
            for (int j=0; j<grid[0].length; j++) {
                if(grid[i][j] == '1' && visited[i][j] == 0) {
                    numIslands++;
                    dfs(grid, visited, i, j);
                }
            }
        }
        return numIslands;
    }

    private void dfs(char[][] grid, int[][] visited, int i, int j) {
        if(i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j] == '0' || visited[i][j] == 1) {
            return;
        }

        visited[i][j] = 1;
        for(int m =0; m<4; m++) {
            dfs(grid, visited, i+directions[m][0], j+directions[m][1]);
        }

    }
}
