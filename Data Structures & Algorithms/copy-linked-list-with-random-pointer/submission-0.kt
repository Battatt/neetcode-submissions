/*
// Definition for a Node.
class Node(var `val`: Int) {
    var next: Node? = null
    var random: Node? = null
}
*/

class Solution {
    fun copyRandomList(head: Node?): Node? {
        val map = mutableMapOf<Node, Node>()

        var current = head
        while (current != null) {
            map[current] = Node(current.`val`)
            current = current.next
        }

        current = head
        while (current != null) {
            val copy = map[current]!!

            if (current.next != null) {
                copy.next = map[current.next!!]!!
            }
            if (current.random != null) {
                copy.random = map[current.random!!]!!
            }

            current = current.next
        }

        return map[head]
    }
}
