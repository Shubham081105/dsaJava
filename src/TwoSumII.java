public class TwoSumII {
    /*In this solution we have to find if two number add upto given target
    when the array is sorted for this we use two pointer approach
    where one pointer stand at left extreme and other at right extreme and
    we calculate sum at each step if sum is equal to target return there indexes
    if sum is greater than array so we know the right extreme should be moved else left
    extreme when sum is less than target if such number dont exist then we return {-1,-1}
    as output array
    Time Complexity:O(N)
    Space Complexity:O(1)
    */
    public int[] twoSum(int[] numbers, int target) {
        int i=0,j=numbers.length-1;
        while(i<j){
            int currSum=numbers[i]+numbers[j];
            if(target==currSum){
                return new int[] {i+1,j+1};
            }else if(currSum>target){
                j--;
            }else{
                i++;
            }
        }
        return new int[] {-1,-1};
    }
}
