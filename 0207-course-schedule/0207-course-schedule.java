class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];

        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<numCourses; i++)
            adj.add(new ArrayList<>());
        for(int[] prerequisite : prerequisites)
        {
            int u = prerequisite[0];  
            int v = prerequisite[1];  
            adj.get(v).add(u);
            indegree[u]++;
        }

        

        Queue<Integer> queue = new LinkedList<>();
        for(int i=0; i<numCourses; i++)
        {
            if(indegree[i] == 0)
                queue.offer(i);
        }

        int completed = 0;
        while(!queue.isEmpty())
        {
            int node = queue.poll();
            completed++;
            for(int i=0; i<adj.get(node).size(); i++)
            {
                int neighbour = adj.get(node).get(i);
                indegree[neighbour]--;
                if(indegree[neighbour]==0)
                    queue.offer(neighbour);
            }
        }
        return completed == numCourses;
    }
}