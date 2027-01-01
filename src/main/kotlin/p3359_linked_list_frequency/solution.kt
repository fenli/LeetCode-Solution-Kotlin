package p3359_linked_list_frequency

/**
 * Example:
 * var li = ListNode(5)
 * var v = li.`val`
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */
class Solution {

    fun frequenciesOfElements(head: ListNode?): ListNode? {
        val frequencyMap = hashMapOf<Int, Int>()

        var headPointer = head

        while (headPointer != null) {
            frequencyMap.merge(headPointer.`val`, 1) { a, b -> a + b }
            headPointer = headPointer.next
        }

        val frequencyNode = ListNode(-1)
        var pointer = frequencyNode

        frequencyMap.values.forEach { frequency ->
            pointer.next = ListNode(frequency)
            pointer = pointer.next!!
        }

        return frequencyNode.next
    }
}
