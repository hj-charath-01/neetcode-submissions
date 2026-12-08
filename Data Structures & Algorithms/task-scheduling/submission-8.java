class Solution {
    public int leastInterval(char[] tasks, int n) {
        if (n == 0) {
            return tasks.length;
        }

        int[] count = new int[26];
        int max = 0;
        for (char task : tasks) {
            count[task - 'A']++;
            max = Math.max(count[task - 'A'], max);
        }

        int maxCount = 0;
        for (int cnt : count) {
            if (cnt == max) {
                maxCount++;
            }
        }

        int time = (max - 1) * (n + 1) + maxCount;
        return Math.max(time, tasks.length);
    }
}
