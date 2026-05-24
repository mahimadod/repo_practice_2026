package TreeNode;

import java.util.*;
public class Practice {

    public void performBFS(int startNode, List<List<Integer>> adj) {
        Queue<Integer> queue = new LinkedList<>();
        HashSet<Integer> visited = new HashSet<>();
        queue.offer(startNode);

        while (!queue.isEmpty()) {
            Integer curr = queue.poll();
            System.out.println(curr);
            visited.add(curr);

            for (Integer x : adj.get(curr)) {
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

    public int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    numIslands(grid, i, j);
                }
            }
        }
        return count;
    }

    public void numIslands(char[][] grid, int i, int j) {
        if (i >= grid.length || j >= grid[0].length || i < 0 || j < 0 || grid[i][j] == '0') {
            return;
        }
        grid[i][j] = '0';
        numIslands(grid, i, j - 1);
        numIslands(grid, i - 1, j);
        numIslands(grid, i, j + 1);
        numIslands(grid, i + 1, j);
    }

    static boolean hasCycle(int nodes, List<List<Integer>> adj) {
        Set<Integer> visited = new HashSet<>();
        for (int i = 0; i < nodes; i++) {
            if (hasCycle(i, nodes, adj, visited)) {
                return true;
            }
        }
        return false;
    }

    static boolean hasCycle(int nodes, int parent, List<List<Integer>> adj, Set<Integer> visited) {
        if (!visited.contains(nodes)) {
            visited.add(nodes);
            for (int x : adj.get(nodes)) {
                if (!visited.contains(x)) {
                    if (hasCycle(x, parent, adj, visited)) {
                        return true;
                    }
                }
            }
        } else {
            return nodes != parent;
        }
        return false;
    }

    boolean hasCycleDirected(int nodes, List<List<Integer>> adj) {
        Set<Integer> visited = new HashSet<>();
        Set<Integer> reVisited = new HashSet<>();
        for (int i = 0; i < nodes; i++) {
            if (hasCycleDirected(i, adj, visited, reVisited)) {
                return true;
            }
        }
        return true;
    }

    boolean hasCycleDirected(int node, List<List<Integer>> adj, Set<Integer> visited, Set<Integer> reVisited) {
        if (!visited.contains(node)) {
            visited.add(node);
            reVisited.add(node);
            for (int x : adj.get(node)) {
                hasCycleDirected(x, adj, visited, reVisited);
            }
            reVisited.remove(node);
        } else {
            if (reVisited.contains(node)) {
                return true;
            }
        }
        return false;
    }
}
