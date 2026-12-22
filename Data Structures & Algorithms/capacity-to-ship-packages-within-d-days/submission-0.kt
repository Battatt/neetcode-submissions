class Solution {
    fun shipWithinDays(weights: IntArray, days: Int): Int {
        val sum = weights.sum()
        var left = maxOf(
            weights.max(),
            (sum + days - 1) / days
        )
        var right = sum

        while (left <= right) {
            val middle = left + (right - left) / 2
        
            var counter = 1
            var hold = 0
            for (weight in weights) {
                if (hold + weight <= middle) {
                    hold += weight
                } else {
                    counter++
                    hold = weight
                    if (counter > days) {
                        break
                    }
                }
            }

            if (counter > days) left = middle + 1
            else right = middle - 1
        }

        return left
    }
}
