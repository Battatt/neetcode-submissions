class Solution {
    fun searchInsert(nums: IntArray, target: Int): Int {
        var left = 0
        var right = nums.lastIndex
        while (left <= right) {
            val middleIndex = (left + right) / 2
            val middleElement = nums[middleIndex]
            if (middleElement > target) {
                right = middleIndex - 1
            } else if (middleElement < target) {
                left = middleIndex + 1
            } else {
                return middleIndex
            }
        }

        return left
    }
}
