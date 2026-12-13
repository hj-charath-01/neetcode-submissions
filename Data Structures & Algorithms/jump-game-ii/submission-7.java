class Solution {
    public int jump(int[] nums) {
        int n = nums.length;

        int[] jumps = new int[n];
        Arrays.fill(jumps, 99999);
        jumps[n - 1] = 0;

        for (int i = n - 2; i >= 0; i--) {
            int end = Math.min(n, i + nums[i] + 1);
            for (int j = i + 1; j < end; j++) {
                jumps[i] = Math.min(jumps[i], 1 + jumps[j]);
            }
        }

        return jumps[0];
    }
}
