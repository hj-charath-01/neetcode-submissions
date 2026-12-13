class Solution {
    public int jump(int[] nums) {
        if (nums.length == 1) {
            return 0;
        }
        if (nums.length == 2) {
            return 1;
        }
        return nextStep(nums, 0);
    }

    public int nextStep(int[] nums, int index) {
        if (index + nums[index] >= nums.length - 1) {
            return 1;
        }

        int nextIndex = index + 1;
        for (int i = nextIndex; i <= index + nums[index]; i++) {
            if (i + nums[i] > nextIndex + nums[nextIndex]) {
                nextIndex = i;
            }
        }
        return nextStep(nums, nextIndex) + 1;
    }
}