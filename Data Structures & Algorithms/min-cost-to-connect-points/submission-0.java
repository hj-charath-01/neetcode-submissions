class DSU {
    int[] parent, size;

    public DSU(int n) {
        this.parent = new int[n];   // stires the start node of the node at index i
        this.size = new int[n];     // number of children of node at index 1

        // each node is its own child and parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;         
        }
        Arrays.fill(size, 1);       
    }

    public boolean union(int u, int v) {
        int pu = find(u), pv = find(v);
        if (pu == pv) return false; // prevents cycle

        if (size[pu] < size[pv]) {
            int temp = pu;
            pu = pv;
            pv = temp;
        }

        size[pu] += size[pv];
        parent[pv] = pu;

        return true;
    }

    private int find(int node) {
        if(parent[node] == node) {
            return node;
        }

        return find(parent[node]);
    }
}

class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        DSU dsu = new DSU(n);

        PriorityQueue<int[]> edges = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // mnahattan distance 
                int dist = Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
                edges.offer(new int[]{dist, i, j});
            }
        }

        int minCost = 0;
        while(!edges.isEmpty()) {
            int[] edge = edges.poll();
            if(dsu.union(edge[1], edge[2])) {
                minCost += edge[0];
            }
        }

        return minCost;
    }
}
