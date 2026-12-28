public class DetectCycleLL {
    /* In this solution we use a clever trick that fast and slow runner imagine if there are
    two runner one fast with 2x speed and other slow with x speed so when fast one complete one circle
    the slow will only complete half circle and when slow one will complete remaining half the fast one
    will also be completing his next circle at same time
    Time Complexity:O(N)
    Space Complexity:O(1)
    */
    public boolean hasCycle(ListNode head) {
        if(head==null){
            return false;
        }
        ListNode slow=head,fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }
}
