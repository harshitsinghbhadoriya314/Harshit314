class Solution {
    public long maxProduct(int[] nums) {
        long max = (long) Math.pow(10, 5);
        long pr = 1;
        int m = 1;
        int ok [][] = new int[nums.length][2];
        int min = Integer.MAX_VALUE - 1;
        for(int i = 0; i < nums.length; i++){
            ok[i][0] = nums[i];
            ok[i][1] = Integer.compare(nums[i] , 0);
        }
        Queue<int []> ans = new PriorityQueue<>((a, b) -> {
            return Integer.compare(Math.abs(a[0]) , Math.abs(b[0]));
        });
        for(int [] n : ok){
            ans.offer(n);
        }
        while (ans.size()> 3){
            ans.remove();
        }
        int zero = 0;
        while (ans.size() > 0){
            int [] t = ans.remove();
            if (t[0] == 0 && zero <= 1){
                m = m * 1;
                zero ++;
            }
            if (zero > 1){
                return 0;
            }
            if (t[0] != 0){
                m = m * t[1];
                pr = pr * t[0];
            }
            min = Math.min(min, Math.abs(t[0]));
        }
        if (min == 0){
            return pr * max * m;
        }
        return (long)((pr * m)/min) * max;
    }
}