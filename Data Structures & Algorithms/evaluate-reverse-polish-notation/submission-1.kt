class Solution {
    fun evalRPN(tokens: Array<String>): Int {
        val stack: MutableList<Int> = mutableListOf()
        for (token in tokens) {
            when (token) {
                in "+-*/" -> {
                    val second = stack.removeLast()
                    val first = stack.removeLast()
                    val result = when (token) {
                        "+" -> {
                            first + second
                        }
                        "-" -> {
                            first - second
                        }
                        "*" -> {
                            first * second
                        }
                        else -> {
                            first / second
                        }
                    }
                    stack.addLast(result)
                }
                else -> {
                    stack.addLast(token.toInt())
                }
            }
        }

        return stack.last()
    }
}
