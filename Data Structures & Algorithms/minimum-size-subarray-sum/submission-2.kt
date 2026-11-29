class Solution {
    fun minSubArrayLen(target: Int, nums: IntArray): Int {
        if (nums.sum() < target) return 0

        var result = nums.size
        var left = 0
        var right = 0
        var sum = nums[0]

        while (right < nums.size) {
            if (sum >= target) {
                if (right - left + 1 < result) result = right - left + 1
                sum -= nums[left]
                left++
            } else {
                right++
                if (right < nums.size) sum += nums[right]
            }
        }
        return result
    }
}
