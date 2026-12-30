public class RemoveNthNodeFromLl {
    /*In this solution we use two pointer fast and slow to solve this in one pass
    we create a distance between fast and slow of n nodes and then if fast is at null so we know
    we have to remove the very first nose so we return head.next if not then we run while
    loop until fast.next!=null and move fast and slow at same rate so distance of n is maintained
    after this slow points to just previos node that we have to remove so we do slow.next=slow.next.next
    and return head;
    Time Complexity:O(N)
    Space Complexity:O(1)
    */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null){
            return head;
        }
        ListNode dummy=new ListNode(-1);
        dummy.next=head;
        ListNode fast=head,slow=head;
        int dist=0;
        while(dist<n){
            fast=fast.next;
            dist++;
        }
        if(fast==null){
            return head.next;
        }
        while(fast.next!=null){
            fast=fast.next;
            slow=slow.next;
        }
        slow.next=slow.next.next;
        return dummy.next;
    }
}
