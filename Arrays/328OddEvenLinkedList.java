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
    public ListNode oddEvenList(ListNode head) {
        //Approach 1

        // ListNode oddummy =new ListNode(0);
        // ListNode evendummy=new ListNode(0);

        // ListNode odd=oddummy;
        // ListNode even=evendummy;
        // int index=1;
        // ListNode curr=head;
        // while(curr!=null){
        //     if(index%2==1){
        //         odd.next=curr;
        //         odd=odd.next;
        //     }else{
        //         even.next=curr;
        //         even=even.next;
        //     }
        //     index++;
        //     curr=curr.next;

        // }
        // even.next=null;
        // odd.next=evendummy.next;
        // return oddummy.next;


        //Approach 2

        if(head==null||head.next==null){
            return head;
        }
        ListNode odd=head;
        ListNode even=head.next;
        ListNode evenhead=head.next;

        while(even!=null && even.next!=null){
            odd.next=even.next;
            odd=odd.next;
            even.next=odd.next;
            even=even.next;

        }
        odd.next=evenhead;
        return head;
    }
}