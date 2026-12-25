class Solution {
    fun search(nums: IntArray, target: Int): Boolean {
        for (num in nums) {
            if (num == target) return true
        }
        return false
    }
}
