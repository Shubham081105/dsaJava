import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    /*In this olution we use hashset to travers entire array
    * to elminate counting same element twice then we check of a element is a starting
    * point by checking if the set contains previous element to that if not then we keep
    * on seeing using set.contains to check how much far the sequence exist keep track by using
    * count variable then after the sequence end compare count and maxCount to get optimal answer after doing this for
    * each element in set we return maxCount
    * Time Complexity:O(N)
    * Space Complexity:O(N)*/
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int a:nums){
            set.add(a);
        }
        int maxCount=0;
        for(int a:set){
            int count=0;
            if(!set.contains(a-1)){
                int temp=a;
                while(set.contains(temp+count)){
                    count++;
                }
            }
            maxCount=Math.max(maxCount,count);
        }
        return maxCount;
    }
}
