class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1] * a[1] + a[0] * a[0], b[1] * b[1] + b[0] * b[0]));

        for (int[] point : points) {
            minHeap.offer(point);
        }

        int[][] closest = new int[k][2];
        for (int i = 0; i < k; i++) {
            closest[i] = minHeap.poll();
        }

        return closest;
    }
}
