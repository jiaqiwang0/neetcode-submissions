class Solution {
    public int countComponents(int n, int[][] edges) {
        // union find
        int[] parent = new int[n]; // idx's parent is parent[idx]
        int[] size = new int[n]; // size[idx] is the current tree size of root idx

        for (int i = 0; i < n; i++) {
            parent[i] = i; // initialize node i's parent as itself
            size[i] = 1; // initialize node i's size as 1
        }

        int component = n;
        for (int[] edge : edges) {
            int rootA = find(parent, edge[0]);
            int rootB = find(parent, edge[1]);

            if (rootA != rootB) { // union if not already connected, i.e. not sharing the same root
                // root with larger size tree becomes the new root, this makes the new tree as shallow as possible
                if (size[rootA] > size[rootB]) {
                    parent[rootB] = rootA;
                    size[rootA] += size[rootB];
                } else {
                    parent[rootA] = rootB;
                    size[rootB] += size[rootA];
                }
                component--;
            }
        }
        return component;
    }

    // find root of node
    private int find(int[] parent, int node) {
        while (node != parent[node]) {
            parent[node] = parent[parent[node]]; // path compression to halve the path
            node = parent[node];
        }
        return node;
    }
}
