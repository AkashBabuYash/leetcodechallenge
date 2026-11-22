class Solution {
    public static void dfs(ArrayList<ArrayList<Integer>> adj,boolean[] vis,int curr){
        vis[curr]=true;
        for(int val:adj.get(curr)){
            if(!vis[val]){
                dfs(adj,vis,val);
            }
        }
    }
    public int makeConnected(int n, int[][] connections) {
        boolean[] vis=new boolean[n];
        int ans=0;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
            
        }

        for(int[] conn:connections){
            int u=conn[0];
            int v=conn[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        if(connections.length<n-1){
            return -1;
        }
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(adj,vis,i);
                ans++;
            }
        }
        return ans-1;
    }
}