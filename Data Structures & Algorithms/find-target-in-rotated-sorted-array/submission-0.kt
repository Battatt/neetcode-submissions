class Solution {
    fun search(nums: IntArray, target: Int): Int {
        var left = 0
        var right = nums.lastIndex

        while (left < right) {
            val middle = left + (right - left) / 2

            if (nums[middle] > nums[right]) {
                left = middle + 1
            } else {
                right = middle
            }
        }
        val start = right


        if (target <= nums.last()) {
            left = start
            right = nums.lastIndex
        } else {
            left = 0
            right = start
        }

        while (left <= right) {
            val middle = left + (right - left) / 2
            if (target > nums[middle]) {
                left = middle + 1
            } else if (target < nums[middle]) {
                right = middle - 1
            } else return middle
        }

        return -1 
    }
}
