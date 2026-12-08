class Solution {
    public int minimumAverageDifference(int[] nums) {
        long [] pr = new long [nums.length];
        long [] su = new long [nums.length];
        int n = nums.length;
        pr[0] = nums[0];
        su[n-1] = nums[n-1];
        for(int i = 1; i < nums.length; i++){
            pr[i] = pr[i-1] + nums[i];
        }
        su[n-1] = nums[n-1];
        for(int j = n-2; j >= 0; j--){
            su[j] = su[j+1] + nums[j]; 
        }
        long diff = 0; 
        long an = Integer.MAX_VALUE;
        long [] ans = new long [2];
        for(int i = 0; i < nums.length; i++){
            long first = pr[i] / (i+1);
            long sec = (i == n-1) ? 0 : su[i+1] /(n-1-i); 
            diff = (long) Math.abs(first - sec);
            if (diff < an){
                ans[0] = diff;
                ans[1] = (int) i;
                an = diff;
            }
        }
        return (int) ans[1];
    }
}