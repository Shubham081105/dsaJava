public class ReverseLL {
    /* In this solution we use three pointer to reverse linked list the curr point to current
    node while prev is used to change the direction of current node direction and next pointer is
    used to keep track of the remaining list
    Time Complexity:O(N)
    Space Complexity:O(1)
    */
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode curr=head,prev=null,next=head.next;
        while(curr!=null){
            curr.next=prev;
            prev=curr;
            curr=next;
            if(next!=null){
                next=next.next;
            }
        }
        return prev;
    }
}
