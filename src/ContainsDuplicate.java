import java.util.*;
public class ContainsDuplicate {
    public boolean containsDuplicate1(int[] nums) {
        /*In this solution we are using set to while continuously traversing
        the element and storing them in set if the current element exist in
        set then we return true else we keep on adding the element in set
        after traversing entire array if no element is duplicate we return
        false output.
        Time complexity:O(N) as we are traversing entire array once and since the hashset lookup takes average O(1)
        Space complexity:O(N) as we are using a hashset to store the element
        */
        Set<Integer> set=new HashSet<>();
        for(int a:nums){
            if(set.contains(a)){
                return true;
            }
            set.add(a);
        }
        return false;
    }
    public boolean containsDuplicate2(int[] nums) {
        /*In this solution we are using two for loops to check if a number is repeated twice in
        the given array
        Time complexity:O(N^2) as we are traversing array for each element of the given array
        Space complexity:O(1)
        */
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j] && i!=j){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean containsDuplicate3(int[] nums){
        /* In this solution we first sort the array and then check if the next element of current
        element is its equal if yes then we return true after traversing entire array if
        no element is found that has same neighbour we return false
        Time complexity:O(NLogN) as we are sorting the array using java inbuilt function and then traversing the entire array once
        Space complexity:O(1)
        */
        Arrays.sort(nums);
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                return true;
            }
        }
        return false;
    }
}
