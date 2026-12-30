public class ReorderList {
    public void reorderList(ListNode head) {
        if(head.next==null || head.next.next==null){
            return ;
        }
        ListNode middle=MiddleNode(head);
        ListNode secondHead=middle.next;
        middle.next=null;
        secondHead=reverse(secondHead);
        ListNode curr=head,next=head.next;
        ListNode temp=secondHead;
        while(temp!=null){
            curr.next=temp;
            temp=temp.next;
            curr.next.next=next;
            curr=next;
            if(next!=null){
                next=next.next;
            }
        }
    }
    private ListNode reverse(ListNode head){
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
    private ListNode MiddleNode(ListNode head){
        ListNode slow=head,fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}
