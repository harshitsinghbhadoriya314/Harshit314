class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int max = Math.min(n, i + lights[i]+1);
                int min = Math.max(0, i - lights[i]);
                diff[min] += 1;
                diff[max] -= 1;
            }
        }
        diff[n] += 1;
        int len = 0;
        int isL = 0;
        int ans = 0;
        for (int i = 0; i <= n; i++) {
            isL += diff[i];
            if (isL != 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }
        return ans;
    }
}