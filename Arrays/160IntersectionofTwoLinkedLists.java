/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // Approach 1

        // int len1=0;
        // int len2=0;
        // ListNode a=headA;
        // ListNode b=headB;
        // while(a!=null){
        //     len1++;
        //     a=a.next;
        // }
        // while(b!=null){
        //     len2++;
        //     b=b.next;
        // }
        // a=headA;
        // b=headB;
        // while(len1<len2){
        //     len2--;
        //     b=b.next;
        // }
        // while(len1>len2){
        //     len1--;
        //     a=a.next;
        // }
        // while(a!=b){
        //     a=a.next;
        //     b=b.next;
        // }
        // return a;

        //Approach2

        ListNode a=headA;
        ListNode b=headB;
        while(a!=b){
            if(a==null){
                a=headB;
            }else{
                a=a.next;
            }
            if(b==null){
                b=headA;
            }else{
                b=b.next;
            }
        }
        return a;
    }
}