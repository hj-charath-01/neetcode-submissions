class MyCircularQueue {
    int k;
    int[] nodes;
    int front, rear;
    int count;

    public MyCircularQueue(int k) {
        this.k = k;
        this.nodes = new int[k];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }
    
    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }

        this.rear = increment(this.rear);
        this.nodes[this.rear] = value;
        ++this.count;
        return true;
    }
    
    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }

        this.front = increment(this.front);
        --count;
        return true;
    }
    
    public int Front() {
        return isEmpty() ? -1 : this.nodes[this.front];
    }
    
    public int Rear() {
        return isEmpty() ? -1 : this.nodes[this.rear];
    }
    
    public boolean isEmpty() {
        return this.count == 0;
    }
    
    public boolean isFull() {
        return this.count == this.k;
    }

    private int increment(int idx) {
        return ++idx % this.k;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */