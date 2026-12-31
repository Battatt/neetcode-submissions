/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun removeNthFromEnd(head: ListNode?, n: Int): ListNode? {
        val dummy = ListNode(0)
        dummy.next = head

        var slow: ListNode? = dummy
        var fast: ListNode? = dummy
        var counter = 0
        while (counter != n) {
            fast = fast?.next
            counter++
        }

        while (fast?.next != null) {
            fast = fast?.next
            slow = slow?.next
        }

        slow?.next = slow?.next?.next

        return dummy.next
    }
}
