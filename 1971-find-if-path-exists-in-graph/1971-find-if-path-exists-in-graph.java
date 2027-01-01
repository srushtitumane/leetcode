class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++)
        {
            int u=edges[i][0];
            int v=edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean visited[]=new boolean[n];
        return dfs(source,destination,adj,visited);
        
    }
    public boolean dfs(int source,int destination,ArrayList<ArrayList<Integer>> adj,boolean[] visited){
        if(source==destination)
            return true;
        visited[source]=true;
        for(int neighbour:adj.get(source)){
            if(!visited[neighbour]){
                if(dfs(neighbour,destination,adj,visited))
                    return true;
            }
        }
        return false;
        
    }
}