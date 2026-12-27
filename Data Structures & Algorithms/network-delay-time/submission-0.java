class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Set<Integer> vis = new HashSet<>();
        Map<Integer, List<int[]>> map = new HashMap<>();
        for (int i = 0; i <= n; i++) {
            map.put(i, new ArrayList<>());
        }
        for (int[] t : times) {
            int s = t[0];
            int d = t[1];
            int c = t[2];

            map.get(s).add(new int[]{d, c});
        }

        int[] sh = new int[n + 1];
        Arrays.fill(sh, Integer.MAX_VALUE);
        sh[k] = 0;

        Queue<Integer> q = new LinkedList<>();
        q.offer(k);

        while(!q.isEmpty()) {
            int curr = q.poll();
            vis.add(curr);

            List<int[]> adj = map.get(curr);
            if (adj == null) {
                continue;
            }
            for (int[] time : adj) {
                int d = time[0];
                int c = time[1];

                sh[d] = Math.min(sh[d], sh[curr] + c);
            }

            int next = -1;
            int min = Integer.MAX_VALUE;
            for (int i = 1; i <= n; i++) {
                if (vis.contains(i)) {
                    continue;
                }
                System.out.println(i + " " + sh[i]);
                if (sh[i] < min) {
                    min = sh[i];
                    next = i;
                }
            }
            q.offer(next);
            System.out.println("\n\n");
        }

        int max = 0;
        for (int i = 1; i <= n; i++) {
            max = Math.max(max, sh[i]);
        }

        return max == Integer.MAX_VALUE ? -1 : max;
    }
}
