class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        boolean[] used = new boolean[n];
        List<int[]> res = new ArrayList<>();

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < n; i++) {
            if (used[i]) {
                continue;
            }

            int[] curr = intervals[i];
            used[i] = true;

            for (int j = i + 1; j < n; j++) {
                int[] next = intervals[j];

                if(isOverlapping(curr, next)) {
                    curr[0] = Math.min(curr[0], next[0]);
                    curr[1] = Math.max(curr[1], next[1]);
                    used[j] = true;
                }
            }

            res.add(curr);
        }

        int[][] merged = new int[res.size()][2];
        for (int i = 0; i < res.size(); i++) {
            merged[i] = res.get(i);
        }

        return merged;
    }

    private boolean isOverlapping(int[] curr, int[] next) {
        // one starts after the other ends
        return !(next[0] > curr[1] || curr[0] > next[1]);
    }
}
