/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun mergeTwoLists(list1: ListNode?, list2: ListNode?): ListNode? {
        val dummy = ListNode(0)
        var tail = dummy

        var head1 = list1
        var head2 = list2
        while (head1 != null && head2 != null) {
            if (head1.`val` < head2.`val`) {
                tail.next = head1
                head1 = head1.next
            } else {
                tail.next = head2
                head2 = head2.next
            }
            tail = tail.next!!
        }

        tail.next = head1 ?: head2

    
        return dummy.next
    }
}
