/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun hasCycle(head: ListNode?): Boolean {
        val hashSet = mutableSetOf<ListNode>()
        var currentNode = head
        while (currentNode != null) {
            if (currentNode in hashSet) return true
            hashSet.add(currentNode)
            currentNode = currentNode.next
        }

        return false
    }
}
