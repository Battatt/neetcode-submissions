class Solution {
    fun search(nums: IntArray, target: Int): Int {
        var left = 0
        var right = nums.lastIndex

        while (left <= right) {
            val middleIndex = (left + right) / 2
            val middleNum = nums[middleIndex]
            if (middleNum == target) {
                return middleIndex
            } else if (middleNum > target) {
                right = middleIndex - 1
            } else {
                left = middleIndex + 1
            }
        }

        return -1
    }
}
