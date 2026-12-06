class MyQueue() {
    val activeStack = ArrayDeque<Int>()
    val auxiliaryStack = ArrayDeque<Int>()

    fun push(x: Int) {
        while (activeStack.isNotEmpty()) {
            auxiliaryStack.addLast(activeStack.removeLast())
        }

        auxiliaryStack.addLast(x)

        while (auxiliaryStack.isNotEmpty()) {
            activeStack.addLast(auxiliaryStack.removeLast())
        }
    }

    fun pop(): Int {
        return activeStack.removeLast()
    }

    fun peek(): Int {
        return activeStack.last()
    }

    fun empty(): Boolean {
        return activeStack.isEmpty()
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * val obj = MyQueue()
 * obj.push(x)
 * val param_2 = obj.pop()
 * val param_3 = obj.peek()
 * val param_4 = obj.empty()
 */
