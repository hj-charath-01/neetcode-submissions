class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        List<int[]> res = new ArrayList<>();

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        res.add(intervals[0]);

        for (int i = 1; i < n; i++) {
            int[] curr = intervals[i];
            int[] lastMerged = res.get(res.size() - 1);

            if (curr[0] <= lastMerged[1]) {
                lastMerged[1] = Math.max(curr[1], lastMerged[1]);
            } else {
                res.add(curr);
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}
