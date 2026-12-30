/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reorderList(head: ListNode?): Unit {
        var slow = head
        var fast = head

        while (fast?.next?.next != null) {
            slow = slow?.next
            fast = fast?.next?.next
        }

        var first = head
        var second = slow?.next
        slow?.next = null

        var prevNode: ListNode? = null
        var currentNode = second
        while (currentNode != null) {
            val nextNode = currentNode.next
            currentNode.next = prevNode
            prevNode = currentNode
            currentNode = nextNode
        }
        second = prevNode

        while (first != null && second != null) {
            val firstNextNode = first.next
            val secondNextNode = second.next

            first.next = second
            second.next = firstNextNode

            first = firstNextNode
            second = secondNextNode
        }
    }
}
