import java.util.*;
public class SlidingWindowMaximum {
    /*In this solution we have to find the maximum integer for given length of window
    for that we have to traverse each window and find the maximum and store it but it is
    time consuming to avoid it we use a montonic deque where we maintain the integer
    in decreasing order so if in valid window if a number greater than lastelement appear
    we remove it as for existing or next window that number cannot be max based on this principle
    we keep the possible maximum candidate in queue and when window size is of K we add the first
    element into ans array
    Time Complexity:O(N)
    Space Complexity:O(N) we might say it is O(K) as we are not going to store more element than
    valid window
    */
    public int[] maxSlidingWindow(int[] nums, int k) {
        if(k==1 || nums.length==1){
            return nums;
        }
        int[] ans=new int[nums.length-k+1];
        int i=0,m=0;
        Deque<Integer> queue=new LinkedList<>();
        for(int j=0;j<nums.length;j++){
            if(!queue.isEmpty() && queue.peekFirst()<i){
                queue.pollFirst();
            }
            while(!queue.isEmpty() && nums[queue.peekLast()]< nums[j]){
                queue.pollLast();
            }
            queue.addLast(j);
            if(j-i+1==k){
                ans[m++]=nums[queue.peek()];
                i++;
            }
        }
        return ans;
    }
}
