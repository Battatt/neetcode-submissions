class Solution {
    fun search(nums: IntArray, target: Int): Boolean {
        var left = 0
        var right = nums.lastIndex

        while (left <= right) {
            val middle = left + (right - left) / 2
            if (nums[middle] == target) return true

            if (nums[left] == nums[middle] && nums[middle] == nums[right]) {
                left++
                right--
                continue
            }

            if (nums[left] <= nums[middle]) {
                if (nums[left] <= target && nums[middle] >= target) {
                    right = middle - 1
                    continue
                } else left = middle + 1
            } else if (nums[right] >= nums[middle]) {
                if (nums[right] >= target && nums[middle] <= target) {
                    left = middle + 1
                    continue
                } else right = middle - 1
            }
        }



        return false
    }
}
