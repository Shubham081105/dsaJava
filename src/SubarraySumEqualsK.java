import java.util.HashMap;

public class SubarraySumEqualsK {
    /*In this solution we are using two for loops to check each subarray possible
    * to find the sum and check if it is equal to k
    * Time Complexity:O(N^2)
    * Space Complexity:O(1)*/

    public int subarraySum(int[] nums, int k) {
        int count=0,sum=0;
//        for(int i=0;i<nums.length;i++){
//            int sum=0;
//            for(int j=i;j<nums.length;j++){
//                sum+=nums[j];
//                if(sum==k){
//                    count++;
//                }
//            }
//        }
//       /*In this solution we try to calculate the subarray sum using prefix hashmap
//       trick where currentSum-prefix[i]=k and we keep on adding the sum while traversing
//       elements and we add the total count of how many time the sum-k appeared
//       Time Complexity:O(N)
//       Space Complexity:O(N)*/
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for(int a:nums){
            sum+=a;
            count+=map.getOrDefault(sum-k,0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
