class Solution {
    public int firstMatchingIndex(String s) 
    {
        int start = 0;
        int n = s.length();
        while (start < n){
            if (s.charAt(start) == s.charAt(n -  start - 1)){
                return start;
            }
            start++;
        }
        return -1;
    }
}