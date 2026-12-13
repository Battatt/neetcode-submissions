class Solution {
    data class Frame(val prefix: StringBuilder, val count: Int)

    fun decodeString(s: String): String {
        val stack = ArrayDeque<Frame>()
        var current = StringBuilder()
        var number = 0

        for (c in s) {
            when (c) {
                in '0'..'9' -> {
                    number = number * 10 + (c - '0')
                }
                '[' -> {
                    stack.addLast(Frame(current, number))
                    current = StringBuilder()
                    number = 0
                }
                ']' -> {
                    val frame = stack.removeLast()
                    repeat(frame.count) {
                        frame.prefix.append(current)
                    }
                    current = frame.prefix
                }
                else -> current.append(c)
            }
        }

        return current.toString()
    }
}
