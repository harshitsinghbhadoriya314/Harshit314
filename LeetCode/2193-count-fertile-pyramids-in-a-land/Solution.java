class Solution {
    public int countPyramids(int[][] grid) {
        int ans = 0;
        int m = grid.length; int n = grid[0].length;
        int [][] dp = new int [m][n];
        int [][] dp1 = new int [m][n];

        for(int i = 0; i < m ;i++){
            for(int j = 0 ; j < n ; j++){
                if (grid[i][j] == 0){
                    dp[i][j] = -1;
                }
                else if ( i == 0 || j == 0 || j == n-1){
                    dp[i][j] = 0;
                }
                else {
                      dp[i][j] = Math.min(dp[i-1][j] , Math.min(dp[i-1][j-1] , dp[i-1][j+1])) + 1;
                      ans += dp[i][j];
                }
            }
        }
        for(int i = m-1; i >= 0 ;i--){
            for(int j = n-1; j >= 0; j--){
                if (grid[i][j] == 0){
                    dp1[i][j] = -1;
                }
                else if (i == m-1 || j == 0 || j == n-1){
                    dp1[i][j] = 0;
                }
                else {
                    dp1[i][j] = Math.min(dp1[i+1][j] , Math.min(dp1[i+1][j-1], dp1[i+1][j+1])) + 1;
                    ans += dp1[i][j];
                }
            }
        }
        return ans;
    }
}