class Solution {
    fun mySqrt(x: Int): Int {
        if (x <= 0) return 0

        var left = 1
        var right = x
        var middle = left + (right - left) / 2

        while (left <= right) {
            when {
                middle < x / middle -> left = middle + 1
                middle > x / middle -> right = middle - 1
                else -> return middle
            }
            middle = left + (right - left) / 2
         }

         return right
    }
}
