import java.util.*;
public class TopKFrequentElements {
    /*In this solution we use hashmap to get the frequency of each element then
    * we use min priority queue to store the element based on there frequency
    * and if the queue size become greater than K we remove the element with smallest
    * frequency
    * Time Complexity:O(NLog K)
    * Space Complexity:O(N) */
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freqMap=new HashMap<>();
        for(int a:nums){
            freqMap.put(a,freqMap.getOrDefault(a,0)+1);
        }
        PriorityQueue<Integer> queue=new PriorityQueue<>((a,b)->freqMap.get(a)-freqMap.get(b));
        for(int a:freqMap.keySet()){
            queue.add(a);
            if(queue.size()>k){
                queue.poll();
            }
        }
        int[] ans=new int[k];
        int i=0;
        for(int a:queue){
            ans[i++]=a;
        }
        return ans;
    }
}
