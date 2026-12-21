class Solution {
    fun minEatingSpeed(piles: IntArray, h: Int): Int {
        val sum = piles.sumOf { it.toLong() }

        var left = ((sum + h - 1) / h).toInt()
        var right = piles.max()

        outerLoop@ while (left <= right) {
            val k = left + (right - left) / 2
            var time = 0
            for (pile in piles) {
                val currentTime = (pile + k - 1) / k
                time += currentTime
                if (time > h) {
                    left = k + 1
                    continue@outerLoop
                }
            }

            right = k - 1
        }

        return left
    }
}
