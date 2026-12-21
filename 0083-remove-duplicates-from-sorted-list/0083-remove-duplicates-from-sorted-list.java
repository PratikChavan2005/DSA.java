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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        HashSet<Integer> set = new HashSet<>();
        ListNode temp = head;
        while(temp!=null){
            if(!set.contains(temp.val)){
                set.add(temp.val);
                ListNode newNode = new ListNode(temp.val);
                tail.next=newNode;
                tail=tail.next;
            }
            temp=temp.next;
        }
       return dummy.next;
    }
}