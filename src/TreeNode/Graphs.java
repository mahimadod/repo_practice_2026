package TreeNode;

import java.util.*;

public class Graphs {
    public static void main(String[] args) {
        int nodes = 4;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < nodes; i++) adj.add(new ArrayList<>());

        // undirected — add both directions
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(3).add(2);
        adj.get(3).add(0);
        adj.get(0).add(3);

        System.out.println(hasCycle(nodes, adj));
    }

    //BFS traversal
    //Input:
    //0 -- 1 -- 2
    //|         |
    //3 ------- 4
    //adj = [[1,3],[0,2],[1,4],[0,4],[2,3]]
    //Output: 0 1 3 2 4
    public void performBFS(int startNode, List<List<Integer>> adj) {
        Queue<Integer> queue = new LinkedList<>();
        HashSet<Integer> visited = new HashSet<>();
        queue.offer(startNode);

        while (!queue.isEmpty()) {
            Integer curr = queue.poll();
            System.out.println(curr);
            visited.add(curr);

            for (int x : adj.get(curr)) {
                if (!visited.contains(x)) {
                    queue.offer(x);
                    visited.add(x);
                }
            }
        }
    }

    void dfs(int node, List<List<Integer>> adj, Set<Integer> visited) {
        if (visited.contains(node)) {
            return;
        } else {
            System.out.println(node);
            visited.add(node);
            for (int x : adj.get(node)) {
                dfs(x, adj, visited);
            }
        }
    }

    int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    sinkIsland(grid, i, j);
                }
            }
        }
        return count;
    }

    void sinkIsland(char[][] grid, int i, int j) {
        if (i < 0 || j < 0 || j >= grid[0].length || i >= grid.length || grid[i][j] == '0') return;
        grid[i][j] = '0';
        sinkIsland(grid, i, j - 1);
        sinkIsland(grid, i - 1, j);
        sinkIsland(grid, i + 1, j);
        sinkIsland(grid, i, j + 1);
    }

    //Cycle Detection in Undirected Graph.
    //Logic
    // Not visited → recurse
    //Visited + not parent → cycle found
    //Visited + is parent → skip
    static boolean hasCycle(int nodes, List<List<Integer>> adj) {
        Set<Integer> visited = new HashSet<>();
        for (int x = 0; x < nodes; x++) {
            if (cyclic(x, -1, adj, visited))
                return true;
        }
        return false;
    }

    static boolean cyclic(int node, int parent, List<List<Integer>> adj, Set<Integer> visited) {
        if (visited.contains(node)) {
            if (node != parent) {
                return true;
            }
        } else {
            visited.add(node);
            for (int x : adj.get(node)) {
                if (!visited.contains(x)) {
                    if (cyclic(x, node, adj, visited))
                        return true;
                }
            }
        }
        return false;
    }

    //has cycle directed
    //lets discuss the conditions
    //1) if not visited -> visit all neighbours + mark visited + mark reVisited + mark Visited False after visiting all nodes
    //2) if visited  + reVisited -> cycle
    //3) if visited + not revisited -> continue

    boolean hasCycleDirected(int nodes, List<List<Integer>> adj) {
        Set<Integer> visited = new HashSet<>();
        Set<Integer> reVisited = new HashSet<>();

        for (int i = 0; i < nodes; i++) {
            if (hasCycleDirected(i, adj, visited, reVisited)) {
                return true;
            }
        }
        return false;
    }

    boolean hasCycleDirected(int node, List<List<Integer>> adj, Set<Integer> visited, Set<Integer> reVisited) {
        if (!visited.contains(node)) {
            visited.add(node);
            reVisited.add(node);
            for (int x : adj.get(node)) {
                if (hasCycleDirected(x, adj, visited, reVisited)) return true;
            }
            reVisited.remove(node);
        } else {
            if (reVisited.contains(node)) {
                return true;
            }
        }
        return false;
    }

    // not in syllabus
    // Find Eventual Safe States.
    List<Integer> eventualSafeNodes(int nodes, List<List<Integer>> adj) {
        Set<Integer> visited = new HashSet<>();
        Set<Integer> reVisited = new HashSet<>();
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < nodes; i++) {
            if (!hasCycleDirected1(i, adj, visited, reVisited)) {
                res.add(i);
            }
        }
        return res;
    }

    private boolean hasCycleDirected1(int i, List<List<Integer>> adj, Set<Integer> visited, Set<Integer> reVisited) {
        if (!visited.contains(i)) {
            visited.add(i);
            reVisited.add(i);
            for (int x : adj.get(i)) {
                if (hasCycleDirected(x, adj, visited, reVisited)) return true;
            }
            reVisited.remove(i);
        } else {
            if (reVisited.contains(i)) {
                return true;
            }
        }
        return false;
    }

    //Topological Sort | DFS
    //Ordering of nodes in a directed graph such that for every edge u → v, node u comes before v in the ordering.
    List<Integer> topologicalSort(int nodes, List<List<Integer>> adj) {
        Stack<Integer> stack = new Stack<>();
        List<Integer> res = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        for (int i = 0; i < nodes; i++) {
            dfs1(i, adj, visited, stack);
        }

        while (!stack.isEmpty()) {
            res.add(stack.pop());
        }

        return res;
    }

    private void dfs1(int i, List<List<Integer>> adj, Set<Integer> visited, Stack<Integer> stack) {
        if (!visited.contains(i)) {
            visited.add(i);

            for (int x : adj.get(i)) {
                dfs1(x, adj, visited, stack);
            }

            stack.push(i);
        }
    }

    //Topological Sort | BFS (Kahn's algo)
    //Ordering of nodes in a directed graph such that for every edge u → v, node u comes before v in the ordering.
    List<Integer> topologicalSortKahn(int nodes, List<List<Integer>> adj) {
        int[] count = new int[nodes];
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < nodes; i++) {
            for (int x : adj.get(i)) {
                count[x]++;
            }

        }
        for (int i = 0; i < nodes; i++) {
            if (count[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            Integer polled = queue.poll();
            res.add(polled);
            for (int x : adj.get(polled)) {
                count[x]--;
                if (count[x] == 0) {
                    queue.add(x);
                }
            }
        }
        return res;
    }

    //Connected Components
    int connectedComponents(int nodes, List<List<Integer>> adj){
        int count=0;
        Set<Integer> visited=new HashSet<>();

        for(int i=0;i<nodes;i++){
            if(!visited.contains(i)){
                count++;
                dfs2(i,adj,visited);
            }
        }
        return count;
    }

    private void dfs2(int i, List<List<Integer>> adj, Set<Integer> visited) {
        if(!visited.contains(i)){
            visited.add(i);
            for (int x : adj.get(i)){
                dfs2(x,adj,visited);
            }
        }else{
            return;
        }
    }

    int[] shortestPath(int src, int nodes, List<List<int[]>> adj){
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        int[] distance=new int[nodes];

        for(int i=0;i<nodes;i++){
            distance[i]=(int)1e9;
        }

        distance[src]=0;
        pq.offer(new int[]{0,src});

        while(!pq.isEmpty()){

            int[] curr = pq.poll();
            int dis = curr[0];
            int node = curr[1];

            for(int i=0;i<adj.get(node).size();i++){
                int edgeWeight = adj.get(node).get(i)[1];
                int adjNode = adj.get(node).get(i)[0];

                if(dis+edgeWeight<distance[adjNode]){
                    distance[adjNode]=dis+edgeWeight;
                    pq.add(new int[]{distance[adjNode],adjNode});
                }
            }

        }
        return distance;
    }

    // linear graph with no cycles always Bipartite
    // linear graph with even cycles always Bipartite
    // linear graph with odd cycles NEVER Bipartite
    boolean isBipartite(int nodes, List<List<Integer>> adj){
        Queue<Integer> queue=new LinkedList<>();
        int[] color=new int[nodes];
        Arrays.fill(color,-1);

        for(int i=0;i<nodes;i++){
            if(color[i] ==-1){
                queue.offer(i);
                color[i]=0; //assign first color

                while(!queue.isEmpty()){
                    int node=queue.poll();
                    for(int x : adj.get(node)){
                        if(color[x]==-1){
                            color[x]= 1 - color[node];
                            queue.offer(x);
                        }else if(color[x]==color[node]){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
