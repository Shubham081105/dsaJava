import java.util.HashMap;

public class TwoSum {
    /*In this solution use a hashmap where the key is the element
    and the value is its position now the solution is based on simple mathematics trick
     x+y=target so here check for current element that target-element exist in map if yes then
     solution exist then send the array of length 2 with current element index and the map.get(value)
     which fetches the index of other element if elemet doesnt exist store the current element with its
     index do this while traversing entire array if still not found tehn return array with {-1,-1} as element
     Time Complexity:O(N) as we traverse the entire array once
     Space Complexity:O(N) we use hashmap to store and retrieve the element of size of array that is N
     */
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int val=target-nums[i];
            if(map.containsKey(val)){
                return new int[]{map.get(val),i};
            }else{
                map.put(nums[i],i);
            }
        }
        return new int[]{-1,-1};
    }
}
