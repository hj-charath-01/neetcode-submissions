class Solution {
    public int jump(int[] nums) {
        int[] jumps = new int[nums.length];
        Arrays.fill(jumps, 99999);

        int goal = nums.length - 1;
        jumps[goal] = 0;
        for (int i = nums.length - 2; i >= 0; i--) {
            int end = Math.min(goal + 1, nums[i] + i + 1);
            for (int j = i + 1; j < end; j++) {
                jumps[i] = Math.min(jumps[i], jumps[j] + 1);
            }
        }

        for (int jump : jumps) {
            System.out.println(jump);
        }

        return jumps[0];
    }
}
