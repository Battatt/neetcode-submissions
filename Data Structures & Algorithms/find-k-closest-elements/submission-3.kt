class Solution {
    fun findClosestElements(arr: IntArray, k: Int, x: Int): List<Int> {
        if (k >= arr.size) return arr.toList()

        var left = 0
        var right = k - 1

        // Считаем сумму расстояний первого окна
        var sum = 0
        for (i in left..right) {
            sum += abs(x - arr[i])
        }

        var minSum = sum
        var resultLeft = 0

        // Перебираем остальные окна
        while (right < arr.lastIndex) {
            // Удаляем расстояние уходящего элемента
            sum -= abs(x - arr[left])

            // Сдвигаем окно
            left++
            right++

            // Добавляем расстояние нового элемента
            sum += abs(x - arr[right])

            if (sum < minSum) {
                minSum = sum
                resultLeft = left
            }
        }

        return arr.slice(resultLeft until resultLeft + k)
    }

    fun abs(value: Int): Int =
        if (value < 0) -value else value
}