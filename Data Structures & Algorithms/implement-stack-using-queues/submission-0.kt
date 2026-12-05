class MyStack() {
    private val firstQueue: ArrayDeque<Int> = ArrayDeque<Int>()
    private val secondQueue: ArrayDeque<Int> = ArrayDeque<Int>()
    private var topElement: Int? = null
    private var isFirstActive: Boolean = true

    fun push(x: Int) {
        if (isFirstActive) firstQueue.addLast(x)
        else secondQueue.addLast(x)

        topElement = x
    }

    fun pop(): Int {
        if (firstQueue.isEmpty() && secondQueue.isEmpty()) throw RuntimeException("Stack is empty")

        if (isFirstActive) {
            while(firstQueue.size > 1) {
                val elem = firstQueue.removeFirst()
                secondQueue.addLast(elem)
                topElement = elem
            }
            isFirstActive = !isFirstActive
            if (secondQueue.isEmpty()) topElement = null
            return firstQueue.removeFirst()
        } else {
            while (secondQueue.size > 1) {
                val elem = secondQueue.removeFirst()
                firstQueue.addLast(elem)
                topElement = elem
            }
            isFirstActive = !isFirstActive
            if (firstQueue.isEmpty()) topElement = null
            return secondQueue.removeFirst()
        }
    }

    fun top(): Int {
        return topElement ?: throw RuntimeException("Stack is empty")
    }

    fun empty(): Boolean {
        return firstQueue.isEmpty() && secondQueue.isEmpty()
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * val obj = MyStack()
 * obj.push(x)
 * val param_2 = obj.pop()
 * val param_3 = obj.top()
 * val param_4 = obj.empty()
 */
