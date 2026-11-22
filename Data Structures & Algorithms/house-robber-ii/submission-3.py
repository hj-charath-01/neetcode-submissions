class Solution:
    def rob(self, nums: List[int]) -> int:
        if len(nums) == 1:
            return nums[0]

        if len(nums) == 2:
            return max(nums[0], nums[1])

        # incl first house, so don't incl last house
        dp = [nums[0], max(nums[0], nums[1])]
        for i in range(2, len(nums) - 1):
            dp.append(max(dp[i - 1], dp[i - 2] + nums[i]))

        # don't incl first house, incl first house
        nums[2] = max(nums[1], nums[2])
        for i in range(3, len(nums)):
            nums[i] = max(nums[i - 1], nums[i - 2] + nums[i])

        return max(nums[len(nums) - 1], dp[len(dp) - 1])