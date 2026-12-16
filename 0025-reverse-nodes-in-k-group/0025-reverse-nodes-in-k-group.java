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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode curr = head;
        ListNode prev = null;
        
        int i = 0;
        while(i < k && curr != null){
            prev = curr;
            curr = curr.next;
            i++;
        }
        if(curr == null && i == k){
            return reverse(head);
        }
        if(curr == null){
            return head;
        }
        ListNode rec = reverseKGroup(curr, k);
        prev.next = null;
        ListNode ret = reverse(head);
        head.next = rec;
        return ret;
    }
    private ListNode reverse(ListNode head){
        if(head == null || head.next == null){
            return head;
        }
        ListNode prevNode = null;
        ListNode currNode = head;
        while(currNode != null){
            ListNode nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
        }
        head = prevNode;
        return head;
    }
}