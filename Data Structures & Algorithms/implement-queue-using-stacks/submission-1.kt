class MyQueue() {
    val outputStack = ArrayDeque<Int>()
    val inputStack = ArrayDeque<Int>()

    fun push(x: Int) {
        inputStack.addLast(x)
    }

    fun pop(): Int {
        if (outputStack.isEmpty()) transferElements()
        return outputStack.removeLast()
    }

    fun peek(): Int {
        if (outputStack.isEmpty()) transferElements()
        return outputStack.last()
    }

    private fun transferElements() {
        if (inputStack.isEmpty()) return

        while (inputStack.isNotEmpty()) {
            outputStack.add(inputStack.removeLast())
        }
    }

    fun empty(): Boolean {
        return inputStack.isEmpty() && outputStack.isEmpty()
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
