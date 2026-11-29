class Solution {
    fun minSubArrayLen(target: Int, nums: IntArray): Int {
        if (nums.sum() < target) return 0

        var result = nums.size
        var left = 0
        var right = 0

        while (right < nums.size) {
            var sum = nums.sumRange(left, right)

            if (sum >= target) {
                if (right - left + 1 < result) result = right - left + 1

                left++
            } else {
                right++
            }
        }



        return result
    }

    fun IntArray.sumRange(fromIndex: Int, toIndex: Int): Int {
        var sum = 0
        for (i in fromIndex..toIndex) {
            sum += this[i]
        }

        return sum
    }
}
