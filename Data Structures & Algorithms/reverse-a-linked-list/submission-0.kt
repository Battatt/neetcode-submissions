/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reverseList(head: ListNode?): ListNode? {
        if (head == null) return null
        val headStack: MutableList<Int> = mutableListOf(head.`val`)

        var current = head.next
        while (current != null) {
            headStack.add(current.`val`)
            current = current.next
        }

        head.`val` = headStack.removeAt(headStack.lastIndex)
        if (!headStack.isEmpty()) {
            var currentNode = ListNode(headStack.removeAt(headStack.lastIndex))
            head.next = currentNode
            while (!headStack.isEmpty()) {
                val newNode = ListNode(headStack.removeAt(headStack.lastIndex))
                currentNode.next = newNode
                currentNode = newNode
            }
        }
        
        return head
    }
}
