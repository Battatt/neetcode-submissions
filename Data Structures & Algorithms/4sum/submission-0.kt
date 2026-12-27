class Solution {
    fun fourSum(nums: IntArray, target: Int): List<List<Int>> {
        val result = mutableListOf<List<Int>>()
        nums.sort()

        for (a in 0 until nums.size - 3) {
            if (a > 0 && nums[a] == nums[a - 1]) continue
            for (b in a + 1 until nums.size - 2) {
                if (b > a + 1 && nums[b] == nums[b - 1]) continue

                var c = b + 1
                var d = nums.lastIndex
                while (c < d) {
                    val sum = nums[a].toLong() + nums[b] + nums[c] + nums[d]
                    if (sum == target.toLong()) {
                        result.add(listOf(
                            nums[a], nums[b], nums[c], nums[d]
                        ))
                        c++
                        d--

                        while (c < d && nums[c] == nums[c - 1]) c++
                        while (c < d && nums[d] == nums[d + 1]) d--
                    } else if (sum > target.toLong()) {
                        d--
                    } else {
                        c++
                    }
                }
            }
        }

        return result
    }
}
