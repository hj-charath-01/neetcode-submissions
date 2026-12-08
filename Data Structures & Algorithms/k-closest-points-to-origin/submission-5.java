class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((b, a) -> Integer.compare(a[1] * a[1] + a[0] * a[0], b[1] * b[1] + b[0] * b[0]));

        for (int[] point : points) {
            maxHeap.offer(point);

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] closest = new int[k][2];
        for (int i = 0; i < k; i++) {
            closest[i] = maxHeap.poll();
        }

        return closest;
    }
}
