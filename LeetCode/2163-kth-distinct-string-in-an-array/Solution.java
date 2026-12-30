class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list = new ArrayList<>();
        HashSet<String> set = new HashSet<>();
        for (String s : arr){
            if (!set.contains(s)){
                set.add(s);
                list.add(s);
            }
            else {
                list.remove(s);
            }
        }
        return list.size() < k ? new String("") : list.remove(k-1);
    }
}