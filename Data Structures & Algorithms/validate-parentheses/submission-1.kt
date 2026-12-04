class Solution {
    fun isValid(s: String): Boolean {
        val stack: MutableList<Char> = mutableListOf()

        for (c in s) {
            when (c) {
                '(' -> stack.add(')')
                '[' -> stack.add(']')
                '{' -> stack.add('}')
                else -> {
                    if (stack.isEmpty()) return false
                    val last = stack.removeAt(stack.lastIndex)
                    if (last != c) return false
                }
            }
        }

        if (stack.isNotEmpty()) return false

        return true
    }
}
