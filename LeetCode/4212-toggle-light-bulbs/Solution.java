class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs){
        HashMap<Integer,Boolean> map = new HashMap<>();
        Queue<Integer> sort = new PriorityQueue<>((a,b) ->{
            return Integer.compare(a,b);
        });
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < bulbs.size(); i++){
            if (map.get(bulbs.get(i)) == null){
                map.put(bulbs.get(i),true);
            }
            else {
                boolean temp = map.get(bulbs.get(i));
                map.put(bulbs.get(i), !temp);
            }
            sort.add(bulbs.get(i));
        }
        int prev = 0;
        while(!sort.isEmpty()){
            int val = sort.poll();
            if (prev != val && map.get(val)){
                ans.add(val);
            }
            prev = val;
        }
        return ans;
    }
}