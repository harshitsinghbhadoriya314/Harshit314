class Solution {
    public int findCenter(int[][] edges) {
        int [][] arr = new int [edges.length * 2][2];
        for(int [] edge : edges){
            int u = edge[0];
            int v = edge[1];
            arr[u][0]++;
            arr[u][1] = u;
            arr[v][0]++;
            arr[v][1] = v;
        }
        Arrays.sort(arr, (a, b) -> {
            return Integer.compare(a[0], b[0]);
        });
        return arr[arr.length - 1][1];
    }
}