public class Movezeros {
    /*In this solution we try to use two pointer approach where i denotes the position
    * where the element traverse by j pointer should be replace with if the element at j
    * position not zero and at same time we increment i by 1 to move it to next positon
    * Time Complexity:O(n)
    * Space Complexity:O(1)*/
    public void moveZeroes(int[] nums) {
        int i=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=0){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
            }
        }
    }
}
