class StockSpanner() {

    private val stack = mutableListOf<Int>()

    fun next(price: Int): Int {
        var counter = 1
        for (i in stack.indices.reversed()) {
            if (stack[i] > price) break
            else counter++
        }

        stack.addLast(price)
        return counter
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * val obj = StockSpanner()
 * val param_1 = obj.next(price)
 */
