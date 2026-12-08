class KthLargest {
    int k;
    PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> b - a);

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int num : nums) {
            heap.offer(num);
        }
    }
    
    public int add(int val) {
        heap.offer(val);
        List<Integer> popped = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            popped.add(heap.poll());
        }

        int kthLargest = popped.get(k - 1);
        for (int num : popped) {
            heap.offer(num);
        }

        return kthLargest;
    }
}
