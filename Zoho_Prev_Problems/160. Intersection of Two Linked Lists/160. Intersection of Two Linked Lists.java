1public class Solution {
2    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
3        if (headA == null || headB == null) return null;
4
5        ListNode a = headA;
6        ListNode b = headB;
7        while (a != b) {
8            a = (a == null) ? headB : a.next;
9            b = (b == null) ? headA : b.next;
10        }
11
12        return a;
13    }
14}