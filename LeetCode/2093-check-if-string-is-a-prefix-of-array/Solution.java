class Solution {
    public boolean isPrefixString(String s, String[] words) {

        for(int i = 1; i < words.length ;i++){
            words[i] = words[i-1] + words[i];
        }
        for(int i = 0; i < words.length; i++){
            if (words[i].equals(s)){
                return true;
            }
        }
        return false;
    }
}