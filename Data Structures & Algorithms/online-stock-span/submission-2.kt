class StockSpanner() {

    private data class Span(
        val price: Int,
        val counter: Int,
    )

    private val stack = mutableListOf<Span>()

    fun next(price: Int): Int {
        var counter = DEFAULT_COUNTER
        while (stack.isNotEmpty() && stack.last().price <= price) {
            counter += stack.removeLast().counter
        }

        stack.addLast(Span(price, counter))
        return counter
    }

    companion object {
        private const val DEFAULT_COUNTER = 1
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * val obj = StockSpanner()
 * val param_1 = obj.next(price)
 */
