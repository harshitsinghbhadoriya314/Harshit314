class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int i = 0;
        while (i < nums.length) {
            map.put(nums[i], i);
            i++;
        }
        int j = 0;
        while (j < operations.length) {
            if (map.get(operations[j][0]) != null) {
                nums[map.get(operations[j][0])] = operations[j][1];
                map.put(operations[j][1], map.get(operations[j][0]));
            }
            j++;
        }
        return nums;
    }
}