class Solution {
    fun simplifyPath(path: String): String {
        val elements = path.split("/").filterNot { it == "." || it.isEmpty()}
        val result = ArrayDeque<String>()
        for (elem in elements) {
            if (elem == "..") {
                if (result.isNotEmpty()) result.removeLast()
            } else {
                result.addLast(elem)
            }
        }

        return "/" + result.joinToString("/")
    }
}
