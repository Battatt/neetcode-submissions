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
        var currentNode = head.next
        while (!headStack.isEmpty() && currentNode != null) {
            val newVal = headStack.removeAt(headStack.lastIndex)
            currentNode!!.`val` = newVal
            currentNode = currentNode.next
        }
        
        return head
    }
}
