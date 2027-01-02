class Solution {
    public int secondHighest(String s) {
        int prev = -1;
        int curr = -1;
        for (char ch : s.toCharArray()) {
            int num = ch - '0';
            if (num >= 0 && num <= 9) {
                if (num > curr){
                    prev = curr;
                    curr = num;
                }
                else if (num < curr && num > prev){
                    prev = num;
                }
            }
        }
        return prev;
    }
}