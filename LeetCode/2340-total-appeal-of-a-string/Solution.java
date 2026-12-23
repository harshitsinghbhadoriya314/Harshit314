class Solution {
    public long appealSum(String s) {
        long[] alpha = new long[26];
        long ans = 0;
        long curr = 0;
        long last = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            last = i + 1 - alpha[ch - 'a'];
            curr += last;
            ans += curr;
            alpha[ch - 'a'] = i+1;
        }
        return ans;
    }
}