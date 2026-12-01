class Solution {
    fun calPoints(operations: Array<String>): Int {
        val stack = mutableListOf<Int>()

        for (operation in operations) {
            when (operation) {
                "C" -> {
                    stack.removeAt(stack.lastIndex)
                }
                "D" -> {
                    stack.add(stack.last() * 2)
                }
                "+" -> {
                    val value = stack[stack.lastIndex - 1] + stack[stack.lastIndex]
                    stack.add(value)
                }
                else -> {
                    stack.add(operation.toInt())
                }
            }
        }

        return stack.sum()
    }
}
