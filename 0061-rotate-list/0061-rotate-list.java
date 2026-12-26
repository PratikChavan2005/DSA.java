/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {

    public static List<Integer> reverse(List<Integer> list, int start, int end) {

        while (start < end) {
            int temp = list.get(start);
            list.set(start, list.get(end));
            list.set(end, temp);

            start++;
            end--;
        }

        return list;
    }

    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null) {
            return head;
        }

        List<Integer> list = new ArrayList<>();

        ListNode temp = head;

        while (temp != null) {
            list.add(temp.val);
            temp = temp.next;
        }

        int n = list.size();
        k = k % n;

        if (k == 0) {
            return head;
        }

        reverse(list, 0, n - 1);
        
        reverse(list, 0, k - 1);
        
        reverse(list, k, n - 1);

        
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int value : list) {
            current.next = new ListNode(value);
            current = current.next;
        }

        return dummy.next;
    }
}