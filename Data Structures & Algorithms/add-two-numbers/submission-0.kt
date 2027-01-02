/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun addTwoNumbers(l1: ListNode?, l2: ListNode?): ListNode? {
        val dummyHead = ListNode(0)
        var current: ListNode? = dummyHead
        var p1 = l1
        var p2 = l2
        var remainder = 0

        while (p1 != null || p2 != null || remainder != 0) {
            val first = p1?.`val` ?: 0
            val second = p2?.`val` ?: 0

            val sum = first + second + remainder
            remainder = sum / 10

            current?.next = ListNode(sum % 10)
            current = current?.next

            p1 = p1?.next
            p2 = p2?.next
        }


        return dummyHead.next
    }
}
