class Solution {
    public long subArrayRanges(int[] nums) {
        int start = 0;
        long ans = 0;
        while (start < nums.length) {
            int last = start;
            long large = (long)nums[last];
            long small = (long)nums[last];
            while (last < nums.length) {
                large = (long)Math.max(large,nums[last]);
                small = (long)Math.min(small,nums[last]);
                long diff = (long)Math.abs(large - small);
                ans += diff;
                last++;
            }
            start++;
        }
        return ans;
    }
}