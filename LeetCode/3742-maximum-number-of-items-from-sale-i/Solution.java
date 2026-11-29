class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int [] ans = new int [budget + 1];
        int mn = Integer.MAX_VALUE;
        for(int i = 0; i < items.length; i++){
            mn = Math.min(items[i][1],mn);
            int count = 0;
            for(int j = 0;j < items.length; j++){
                if (items[j][0] % items[i][0] == 0){
                    count++;  
                }
            }
            for(int j = budget; j >= items[i][1]; j--){
                ans[j] = Math.max(ans[j], ans[j- items[i][1]] + count);
            }
        }
        int result = 0;
        for(int k = 0; k <= budget; k++){
            result = Math.max(result , ans[k] + (budget - k) / mn);
        }
        return result;
    }
}