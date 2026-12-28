public class MergeTwoLL {
    /* In this solution we traverse both list side by side and do changes in first list
    if the first list values is less than or equal to second list we move the first list to next and prev pointer
    moves to the current list1 value as the list 2 value is going to be inserted in between current value and
    prev value
    Time Complexity:O(m+n)
    Space Complexity:O(1)
    */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null){
            return list2;
        }
        if(list2==null){
            return list1;
        }
        ListNode dummy=new ListNode(-1);
        dummy.next=list1;
        ListNode temp1=list1,temp2=list2,prev=dummy,next2=temp2.next;;
        while(temp1!=null && temp2!=null){
            if(temp1.val<=temp2.val){
                prev=temp1;
                temp1=temp1.next;
            }else{
                prev.next=temp2;
                temp2.next=temp1;
                temp2=next2;
                if(next2!=null){
                    next2=next2.next;
                }
                prev=prev.next;
            }
        }
        if(temp2!=null){
            prev.next=temp2;
        }
        return dummy.next;
    }
}
