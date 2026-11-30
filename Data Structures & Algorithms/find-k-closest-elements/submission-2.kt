class Solution {
    fun findClosestElements(arr: IntArray, k: Int, x: Int): List<Int> {
        if (k >= arr.size) return arr.toList()

        var left = 0
        var right = k - 1
        var minSum = Int.MAX_VALUE
        var resultLeft = 0
        var resultRight = k - 1
        while (right < arr.size) {

            var sum = 0
            for (i in left..right) {
                sum += abs(x - arr[i])
            }

            if (sum < minSum) {

                minSum = sum
                resultLeft = left
                resultRight = right
            }

            left++
            right++
        }

        

        var result = mutableListOf<Int>()
        for (i in resultLeft..resultRight) {
            result.add(arr[i])
        }
        return result
    }

    fun abs(`val`: Int): Int = if (`val` < 0) -`val` else `val`
}
