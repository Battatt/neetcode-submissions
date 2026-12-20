class Solution {
    fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {
        if (matrix.isEmpty()) return false

        var top = 0
        var bottom = matrix.lastIndex

        while (top <= bottom) {
            val middleArrIndex = top + (bottom - top) / 2
            val middleArr = matrix[middleArrIndex]
            if (target > middleArr.last()) {
                top = middleArrIndex + 1
                continue
            } else if (target < middleArr.first()) {
                bottom = middleArrIndex - 1
                continue
            }

            var left = 0
            var right = middleArr.lastIndex
            while (left <= right) {
                val middleElementIndex = left + (right - left) / 2
                val middleElement = middleArr[middleElementIndex]
                if (target < middleElement) {
                    right = middleElementIndex - 1
                } else if (target > middleElement) {
                    left = middleElementIndex + 1
                } else return true
            }

            return false
        }

        return false
    }
}
