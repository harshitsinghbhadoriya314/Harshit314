class Solution {
    public String replaceDigits(String s) {
        StringBuilder cop = new StringBuilder(s);
        for(int i = 1; i < s.length(); i += 2){
            char temp = shift(s.charAt(i-1), Integer.parseInt(s.substring(i, i+1)));
            cop.setCharAt(i, temp);
        }
        return cop.toString();
    }
    char shift(char st , int num){
        return (char)(st + num);
    }
}