class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int []> ans = new ArrayList<>();
        boolean [][] ok = new boolean [land.length][land[0].length];
        for(int row = 0; row < land.length; row++){
            for(int col = 0; col < land[0].length; col++){
                if (land[row][col] == 1 && !ok[row][col]){
                    int row1 = row ; int col1 = col;
                    for(int x = row ; x < land.length && land[x][col] == 1 && !ok[x][col] ; x++){
                        for(int y = col ; y < land[0].length && land[row][y] == 1 && !ok[row][y] ; y++){
                            col1 = y;
                        }
                        row1 = x;
                    }
                    for(int x = row ; x <= row1; x++){
                        for(int y = col ; y <= col1 ; y++){
                            ok[x][y] = true;
                        }
                    }
                    ok[row][col] = true;
                    int [] temp = new int[]{row, col, row1, col1};
                    ans.add(temp);
                }
            }
        }
        return ans.toArray(new int [ans.size()][]);
    }
}